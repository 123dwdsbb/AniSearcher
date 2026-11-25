package org.example.anisearcher.anisearcher.tools;

import dev.langchain4j.agent.tool.Tool;
import org.example.anisearcher.anisearcher.api.TraceMoeApiClient;
import org.example.anisearcher.anisearcher.dto.TraceMoeResponse;
import org.example.anisearcher.anisearcher.pojo.TraceMoeResult;
import org.springframework.stereotype.Component;

@Component
public class TraceMoeTool {
    private final TraceMoeApiClient traceMoeApiClient;

    public TraceMoeTool(TraceMoeApiClient traceMoeApiClient) {
        this.traceMoeApiClient = traceMoeApiClient;
    }

    @Tool("当用户提供动漫URL时，调用以图搜番引擎，识别出自哪部作品、第几集、几分几秒")
    public String searchAnimeFromImage(byte[] bytes, String imageUrl) {
        System.out.println("start-search" + imageUrl);
        try {
            TraceMoeResponse traceMoeResponse = traceMoeApiClient.searchAnimeFromImage(imageUrl);
            if (traceMoeResponse == null || traceMoeResponse.getResult() == null || traceMoeResponse.getResult().isEmpty()) {
                return "can't find any anime";
            }
            TraceMoeResult bestMatch = traceMoeResponse.getResult().get(0);
            int seconds = bestMatch.getFrom().intValue();
            int minutes = seconds / 60;
            seconds = seconds % 60;
            String name = bestMatch.getFilename();
            return String.format("""
                            【截图检索成功】：
                            - 识别出番剧名字：%s
                            - 匹配集数：第 %s 集
                            - 时间点：约 %02d分%02d秒 处
                            - 相似匹配度：%.2f%%
                            - 切片视频预览链接：%s
                            """,
                    name,
                    bestMatch.getEpisode() != null ? bestMatch.getEpisode() : "未知",
                    minutes, seconds,
                    bestMatch.getSimilarity() * 100,
                    bestMatch.getVideo()
            );
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("An error occurred during the search: " + e.getMessage());
            return "an error occurred during the search";

        }
    }


}
