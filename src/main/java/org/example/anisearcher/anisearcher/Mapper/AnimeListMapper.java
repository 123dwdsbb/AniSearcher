package org.example.anisearcher.anisearcher.Mapper;

import org.apache.ibatis.annotations.*;
import org.example.anisearcher.anisearcher.entity.AnimeWatchList;

import java.util.List;

@Mapper
public interface AnimeListMapper {
    @Select("SELECT * FROM anime_watchlist WHERE title = #{title} LIMIT 1")
    AnimeWatchList findByTitle(String title);

    @Insert("INSERT INTO anime_watchlist(title , status, continue_epsilon, rating, cover_url) VALUES(#{title}, #{status}, #{continueEpsilon}, #{rating}, #{coverUrl})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(AnimeWatchList animeWatchList);

    @Update("UPDATE anime_watchlist SET status = #{status}, continue_epsilon = #{continueEpsilon} , rating = #{rating}, cover_url = #{coverUrl} WHERE title = #{title}")
    int update(AnimeWatchList animeWatchList);

    @Select("SELECT *FROM anime_watchlist WHERE status = #{status} ORDER BY update_time DESC")
    List<AnimeWatchList> listbyStatus(@Param("status") String status);

    @Select("SELECT * FROM anime_watchlist ORDER BY status DESC")
    List<AnimeWatchList> listAll();
}
