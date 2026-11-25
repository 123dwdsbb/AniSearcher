package org.example.anisearcher.anisearcher.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AnimeWatchList {
    private int id;
    private String title;
    private String status;//wish , DOING,DONE
    private int continueEpsilon;
    private double rating;
    private String coverUrl;
    private LocalDateTime createDateTime;
    private LocalDateTime updateDateTime;
}
