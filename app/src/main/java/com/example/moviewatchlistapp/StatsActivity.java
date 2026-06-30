package com.example.moviewatchlistapp;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import java.util.Locale;

public class StatsActivity extends Activity {

    private MovieDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stats);

        db = MovieDatabase.getInstance(this);

        TextView tvStatsUser = findViewById(R.id.tvStatsUser);
        TextView tvTotalMovies = findViewById(R.id.tvTotalMovies);
        TextView tvWatchedMovies = findViewById(R.id.tvWatchedMovies);
        TextView tvNotWatchedMovies = findViewById(R.id.tvNotWatchedMovies);
        TextView tvAverageRating = findViewById(R.id.tvAverageRating);

        Button btnBackHome = findViewById(R.id.btnBackHome);

        String studentName = getIntent().getStringExtra("studentName");
        int countFromIntent = getIntent().getIntExtra("moviesCount", 0);

        int totalMovies = db.movieDao().getMoviesCount();
        int watchedMovies = db.movieDao().getWatchedCount();
        int notWatchedMovies = db.movieDao().getNotWatchedCount();
        double averageRating = db.movieDao().getAverageRating();

        tvStatsUser.setText("User: " + studentName + " | Count from Intent: " + countFromIntent);
        tvTotalMovies.setText("Total Movies: " + totalMovies);
        tvWatchedMovies.setText("Watched Movies: " + watchedMovies);
        tvNotWatchedMovies.setText("Not Watched Movies: " + notWatchedMovies);
        tvAverageRating.setText("Average Rating: " + String.format(Locale.getDefault(), "%.1f", averageRating) + "/5");

        btnBackHome.setOnClickListener(v -> finish());
    }
}