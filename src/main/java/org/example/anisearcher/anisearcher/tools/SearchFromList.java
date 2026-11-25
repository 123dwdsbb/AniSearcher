package org.example.anisearcher.anisearcher.tools;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import org.example.anisearcher.anisearcher.Mapper.AnimeListMapper;
import org.example.anisearcher.anisearcher.entity.AnimeWatchList;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SearchFromList {
    private final AnimeListMapper animeListMapper;
    public SearchFromList(AnimeListMapper animeListMapper) {
        this.animeListMapper = animeListMapper;
    }
    @Tool("name:queryWatchList description:查询个人追番清单，支持筛选状态：WISH(想看)、DOING(在看)、DONE(看过)，不填则返回全部追番记录,只能填入英文")
    public String  queryWatchList(@P("筛选状态：WISH(想看)、DOING(在看)、DONE(看过)，查全部填空字符串")String status){
        System.out.println("searching" + status);
        try {
            List<AnimeWatchList> result = animeListMapper.listbyStatus(status != null && !status.isEmpty() ? status : null);

            if (status == null || status.isEmpty()) {
                return String.join("\n", animeListMapper.listAll().stream().map(animeWatchList -> String.format("- 《%s》 | 状态: %s | 看到第 %d 集 | 评分: %s\n", animeWatchList.getTitle(),
                        animeWatchList.getStatus(),
                        animeWatchList.getContinueEpsilon(),
                        animeWatchList.getRating())).collect(Collectors.toList()));
            }
            return String.join("\n", result.stream().map(animeWatchList -> String.format("- 《%s》 | 状态: %s | 看到第 %d 集 | 评分: %s\n", animeWatchList.getTitle(),
                    animeWatchList.getStatus(),
                    animeWatchList.getContinueEpsilon(),
                    animeWatchList.getRating())).collect(Collectors.toList()));
        }catch (Exception e){
            e.printStackTrace();
            return "Error occurred while searching anime info";
        }
    }

}
