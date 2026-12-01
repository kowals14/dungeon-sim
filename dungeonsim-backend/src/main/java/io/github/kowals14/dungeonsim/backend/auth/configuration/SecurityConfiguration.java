package io.github.kowals14.dungeonsim.backend.auth.configuration;

import io.github.kowals14.dungeonsim.backend.auth.filter.GitHubTokenAuthFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    private final GitHubTokenAuthFilter gitHubTokenAuthFilter;

    public SecurityConfiguration(
            GitHubTokenAuthFilter gitHubTokenAuthFilter
    ) {
        this.gitHubTokenAuthFilter = gitHubTokenAuthFilter;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
            .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth.requestMatchers("/api/public/**")
                                               .permitAll()
                                               .anyRequest()
                                               .authenticated())
            .addFilterBefore(gitHubTokenAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
