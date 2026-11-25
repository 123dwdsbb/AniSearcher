package org.example.anisearcher.anisearcher.tools;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import org.example.anisearcher.anisearcher.Mapper.AnimeListMapper;
import org.example.anisearcher.anisearcher.entity.AnimeWatchList;
import org.springframework.stereotype.Component;

@Component
public class WatchListTools {
    private final AnimeListMapper animeListMapper;

    public WatchListTools(AnimeListMapper animeListMapper) {
        this.animeListMapper = animeListMapper;
    }
    @Tool("根据用户要求将番剧添加到追番清单中，或者更新现有番剧的观看状态和集数进度(不提供查询服务)")
    public String addAnimeToWatchList(
            @P("番剧名称") String title,
            @P("观看状态为WISH(想看)、DOING(在看)、DONE(看过)") String status,
            @P("当前集数") int continueEpsilon,
            @P("评分") float rating,
            @P("封面URL") String coverUrl
    ){
        System.out.println("adding " + title + " to watch list" + "status: " + status + "continueEpsilon: " + continueEpsilon + "rating: " + rating + "coverUrl: " + coverUrl);
        try{
            AnimeWatchList existing = animeListMapper.findByTitle(title);
            if(existing != null){
                existing.setStatus(status);
                existing.setContinueEpsilon(continueEpsilon != 0 ? continueEpsilon : existing.getContinueEpsilon());
                if(rating != 0)existing.setRating(rating);
                if(coverUrl != null && !coverUrl.isEmpty())existing.setCoverUrl(coverUrl);
                animeListMapper.update(existing);
                return "updated " + title + " in watch list";
            }else {
                AnimeWatchList newItem = new AnimeWatchList();
                newItem.setTitle(title);
                newItem.setStatus(status != null ? status : "WISH");
                newItem.setContinueEpsilon(continueEpsilon != 0 ? continueEpsilon : newItem.getContinueEpsilon());
                newItem.setRating(rating);
                newItem.setCoverUrl(coverUrl);
                animeListMapper.insert(newItem);
                return "added " + title + " to watch list";
            }
        }catch (Exception e){
            return "failed to add " + title + " to watch list, error: " + e.getMessage();
        }
    }
}
