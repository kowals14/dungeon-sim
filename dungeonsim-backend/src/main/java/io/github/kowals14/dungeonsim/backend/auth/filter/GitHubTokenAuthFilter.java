package io.github.kowals14.dungeonsim.backend.auth.filter;

import io.github.kowals14.dungeonsim.backend.auth.dto.GitHubUser;
import io.github.kowals14.dungeonsim.backend.auth.entity.User;
import io.github.kowals14.dungeonsim.backend.auth.repository.UserRepository;
import io.github.kowals14.dungeonsim.backend.auth.service.GitHubUserService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class GitHubTokenAuthFilter extends OncePerRequestFilter {

    private final GitHubUserService githubUserService;
    private final UserRepository userRepository;

    public GitHubTokenAuthFilter(
            GitHubUserService githubUserService,
            UserRepository userRepository
    ) {
        this.githubUserService = githubUserService;
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        String token = extractToken(request);

        if (token == null) {
            filterChain.doFilter(request, response);
            return;
        }

        try {
            GitHubUser githubUser = githubUserService.fetchUserFromToken(token);
            User user = userRepository.findById(githubUser.getId())
                                      .orElseGet(() -> createUserFromGithub(githubUser));
            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
            authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            SecurityContextHolder.getContext()
                                 .setAuthentication(authentication);

        }
        catch (Exception ex) {
            SecurityContextHolder.clearContext();
        }

        filterChain.doFilter(request, response);
    }

    private String extractToken(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            return header.substring(7);
        }
        return null;
    }

    private User createUserFromGithub(GitHubUser gitHubUser) {
        User user = new User();
        user.setId(gitHubUser.getId());
        user.setUsername(gitHubUser.getLogin());
        user.setEmail(gitHubUser.getEmail());
        return userRepository.save(user);
    }
}