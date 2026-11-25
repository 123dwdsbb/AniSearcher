package org.example.anisearcher.anisearcher.tools;

import dev.langchain4j.agent.tool.Tool;
import org.example.anisearcher.anisearcher.api.BgmApiClient;
import org.example.anisearcher.anisearcher.api.TraceMoeApiClient;
import org.example.anisearcher.anisearcher.dto.BGMResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
@Component
public class AnimeSearchTools {
    private final RestClient restClient;

    public AnimeSearchTools(RestClient restClient) {
        this.restClient = restClient;
    }
    @Tool("根据推理出的番剧名称或者关键词，查询番剧的相关情况")
    public String searchAnimeInfo(String animeName) {
        System.out.println("start-search" + animeName);
        try {
            BgmApiClient bgmApiClient = new BgmApiClient(restClient);
            BGMResponse bgmResponse = bgmApiClient.searchAnime(animeName);
            if (bgmResponse == null
                    || bgmResponse.getSubject() == null
                    || bgmResponse.getSubject().isEmpty()) {
                return "No similar anime found";
            }
            BGMResponse.BGMSubject resultSubject = bgmResponse.getSubject().get(0);
            if(resultSubject.getName_cn() == null){
                resultSubject.setName_cn(resultSubject.getName());
            }
            return String.format("Found anime: %s, %s, %s, %s, %s, %s, %s, %s",
                    resultSubject.getName(),
                    resultSubject.getName_cn(),
                    resultSubject.getSummary(),
                    resultSubject.getDate(),
                    resultSubject.getImages().getLarge(),
                    resultSubject.getRating().getScore(),
                    resultSubject.getRating().getRank(),
                    resultSubject.getRating().getTotal());
        } catch (Exception e) {
            e.printStackTrace();
            return "Error occurred while searching anime info";
        }
    }

    }


