package io.github.kowals14.dungeonsim.client.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.kowals14.dungeonsim.shared.dto.TestDTO;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiClient {

    private final HttpClient httpClient;
    private final String baseUrl;
    private final ObjectMapper mapper;

    public ApiClient(String baseUrl) {
        this.httpClient = HttpClient.newHttpClient();
        this.baseUrl = baseUrl;
        this.mapper = new ObjectMapper();
    }

    public String testGetRequest(Long id) throws URISyntaxException, IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(baseUrl + "/api/test?id=" + id.toString()))
                .build();

        HttpResponse<String> response =
                httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        return mapper.readValue(response.body(), TestDTO.class).body();
    }


}
