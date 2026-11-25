package org.example.anisearcher.anisearcher.pojo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TraceMoeResult {
    private AnilistInfo anilist;
    private Object episode;
    private Double from;
    private Double to;
    // 相似度匹配率 (0.0 ~ 1.0)
    private Double similarity;
    // 截图片段预览视频/图片
    private String video;
    private String image;
    private String filename;
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AnilistInfo {
        private String nativeName;
        private String romaji;
        private String englishName;
        @JsonProperty("native")
        public void setNativeTitle(String nativeName) {
            this.nativeName = nativeName;
        }
}
}


