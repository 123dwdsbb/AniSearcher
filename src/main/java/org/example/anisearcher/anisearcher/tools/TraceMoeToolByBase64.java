package org.example.anisearcher.anisearcher.tools;

import dev.langchain4j.agent.tool.Tool;
import org.example.anisearcher.anisearcher.api.TraceMoeApiClient;
import org.example.anisearcher.anisearcher.dto.TraceMoeResponse;
import org.example.anisearcher.anisearcher.pojo.TraceMoeResult;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;

@Component
public class TraceMoeToolByBase64 {
    private final TraceMoeApiClient traceMoeApiClient;
    public TraceMoeToolByBase64(TraceMoeApiClient traceMoeApiClient) {
        this.traceMoeApiClient = traceMoeApiClient;
    }
    public String searchAnimeFromImage(byte @NonNull [] image , String contentType) {
        System.out.println("start-search-by-image -------------------> " + image.length + "byte");
        try {
            TraceMoeResponse traceMoeResponse = traceMoeApiClient.searchAnimeFromImage(image,contentType);
            if(traceMoeResponse == null || traceMoeResponse.getResult() == null || traceMoeResponse.getResult().isEmpty()){
                return "can't find any anime";
            }
            TraceMoeResult bestmatch = traceMoeResponse.getResult().get(0);
            int seconds = bestmatch.getFrom().intValue();
            int minutes = seconds / 60;
            seconds = seconds % 60;
            String name =bestmatch.getFilename();;
            return String.format("""
                            【截图检索成功】：
                            - 识别出番剧名字：%s
                            - 匹配集数：第 %s 集
                            - 时间点：约 %02d分%02d秒 处
                            - 相似匹配度：%.2f%%
                            - 切片视频预览链接：%s
                            """,
                    name,
                    bestmatch.getEpisode() != null ? bestmatch.getEpisode() : "未知",
                    minutes, seconds,
                    bestmatch.getSimilarity() * 100,
                    bestmatch.getVideo()
            );
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("An error occurred during the search: " + e.getMessage());
            return "an error occurred during the search";
        }
    }}