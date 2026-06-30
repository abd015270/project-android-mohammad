package com.example.moviewatchlistapp;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface MovieDao {

    @Insert
    void insert(Movie movie);

    @Delete
    void delete(Movie movie);

    @Query("SELECT * FROM movies ORDER BY id DESC")
    List<Movie> getAllMovies();

    @Query("DELETE FROM movies")
    void deleteAllMovies();

    @Query("SELECT * FROM movies WHERE title LIKE '%' || :keyword || '%' OR genre LIKE '%' || :keyword || '%' ORDER BY id DESC")
    List<Movie> searchMovies(String keyword);

    @Query("SELECT COUNT(*) FROM movies")
    int getMoviesCount();

    @Query("SELECT COUNT(*) FROM movies WHERE watched = 1")
    int getWatchedCount();

    @Query("SELECT COUNT(*) FROM movies WHERE watched = 0")
    int getNotWatchedCount();

    @Query("SELECT IFNULL(AVG(rating), 0) FROM movies")
    double getAverageRating();
}