package org.example.anisearcher.anisearcher.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.security.auth.Subject;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BGMResponse {
    private int total;
    @JsonProperty("data")
    private List<BGMSubject> subject;
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BGMSubject{
        private int id;
        private String name;
        private String name_cn;
        private String summary;
        private Rating rating;
        private String date;
        private BGMImages images;

    }
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Rating {
        private Double score;      // 评分，如 8.5
        private Integer rank;      // 排名
        private Integer total;     // 评分人数

    }
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BGMImages{
        private String large;
        private String grid;
        private String medium;
        private String small;
    }


}
