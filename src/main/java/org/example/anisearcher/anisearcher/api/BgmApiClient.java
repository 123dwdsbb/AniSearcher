package org.example.anisearcher.anisearcher.api;

import org.example.anisearcher.anisearcher.dto.BGMResponse;
import org.example.anisearcher.anisearcher.pojo.Anime_request;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class BgmApiClient {
    private final RestClient restClient;

    public BgmApiClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public BGMResponse searchAnime(String animeName) {
        Anime_request animeRequest = new Anime_request(
                animeName,
                "match",
                new Anime_request.Filter(List.of(2))
        );
        return restClient.post()
                .uri("/search/subjects")
                .header("User-Agent", "AniSearcher/1.0")
                .body(animeRequest)
                .retrieve()
                .body(BGMResponse.class);
    }
}
