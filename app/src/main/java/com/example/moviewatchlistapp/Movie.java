package com.example.moviewatchlistapp;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "movies")
public class Movie {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String title;
    public String genre;
    public int year;
    public int rating;
    public boolean watched;
    public String note;

    public Movie() {
    }

    @Ignore
    public Movie(String title, String genre, int year, int rating, boolean watched, String note) {
        this.title = title;
        this.genre = genre;
        this.year = year;
        this.rating = rating;
        this.watched = watched;
        this.note = note;
    }

    public String getDisplayText() {
        String watchedText = watched ? "Watched" : "Not Watched";

        return title +
                "\nGenre: " + genre +
                "\nYear: " + year +
                "\nRating: " + rating + "/5" +
                "\nStatus: " + watchedText +
                "\nNote: " + note;
    }
}