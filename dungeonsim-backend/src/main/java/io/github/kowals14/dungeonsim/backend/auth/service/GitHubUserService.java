package io.github.kowals14.dungeonsim.backend.auth.service;

import io.github.kowals14.dungeonsim.backend.auth.dto.GitHubUser;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

@Service

public class GitHubUserService {

    private final RestClient restClient;

    public GitHubUserService(RestClient.Builder builder) {
        this.restClient = builder.baseUrl("https://api.github.com")
                                 .build();
    }

    public GitHubUser fetchUserFromToken(String token) throws Exception {
        try {
            return ((RestClient.RequestHeadersSpec) restClient
                    .get()
                    .uri("/user")
                    .header("Authorization", "Bearer " + token))
                    .retrieve()
                    .body(GitHubUser.class);
        }
        catch (RestClientResponseException ex) {
            if (ex.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                throw new Exception("Invalid GitHub token");
            }
            throw ex;
        }
    }
}
