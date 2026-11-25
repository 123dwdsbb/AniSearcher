package org.example.anisearcher.anisearcher.api;

import org.example.anisearcher.anisearcher.dto.TraceMoeResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.MediaType;
import org.springframework.http.client.MultipartBodyBuilder;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class TraceMoeApiClient {
    private final RestClient restClient;
    public TraceMoeApiClient(@Qualifier("traceMoeClient") RestClient restClient) {
        this.restClient = restClient;
    }
    public TraceMoeResponse searchAnimeFromImage(String imageUrl) {
        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .host("api.trace.moe")
                        .path("/search")
                        .queryParam("url", imageUrl)
                        .queryParam("cutBorders", true)
                        .queryParam("anilistInfo", true)
                        .build())
                .retrieve()
                .body(TraceMoeResponse.class);

    }
    public TraceMoeResponse searchAnimeFromImage(byte[] image, String contentType) {
        MultipartBodyBuilder builder = new MultipartBodyBuilder();
        builder.part("file", new ByteArrayResource(image) {
            @Override
            public String getFilename() {
                return "image";
            }
        }).contentType(MediaType.parseMediaType(contentType != null ? contentType : "image/jpeg"));

        return restClient.post()
                .uri(uriBuilder -> uriBuilder
                        .path("/search")
                        .queryParam("anilistInfo", true)
                        .build())
                .contentType(MediaType.MULTIPART_FORM_DATA)
                .body(builder.build())
                .retrieve()
                .body(TraceMoeResponse.class);
    }
}