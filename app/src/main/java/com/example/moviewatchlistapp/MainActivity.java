package com.example.moviewatchlistapp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends Activity {

    private MovieDatabase db;
    private ListView lvMovies;
    private EditText etSearch;
    private List<Movie> currentMovies = new ArrayList<>();

    private final String studentName = "Mohammad";
    private final int studentNumber = 12345;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = MovieDatabase.getInstance(this);

        TextView tvWelcome = findViewById(R.id.tvWelcome);
        etSearch = findViewById(R.id.etSearch);
        lvMovies = findViewById(R.id.lvMovies);

        Button btnSearch = findViewById(R.id.btnSearch);
        Button btnAddMovie = findViewById(R.id.btnAddMovie);
        Button btnStats = findViewById(R.id.btnStats);
        Button btnDeleteAll = findViewById(R.id.btnDeleteAll);

        tvWelcome.setText("Welcome " + studentName + " | ID: " + studentNumber);

        btnAddMovie.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddMovieActivity.class);

            intent.putExtra("studentName", studentName);
            intent.putExtra("studentNumber", studentNumber);

            startActivity(intent);
        });

        btnStats.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, StatsActivity.class);

            intent.putExtra("studentName", studentName);
            intent.putExtra("moviesCount", db.movieDao().getMoviesCount());

            startActivity(intent);
        });

        btnSearch.setOnClickListener(v -> {
            String keyword = etSearch.getText().toString().trim();

            if (keyword.isEmpty()) {
                loadMovies();
            } else {
                currentMovies = db.movieDao().searchMovies(keyword);
                showMovies(currentMovies);
            }
        });

        btnDeleteAll.setOnClickListener(v -> {
            db.movieDao().deleteAllMovies();
            Toast.makeText(this, "All movies deleted", Toast.LENGTH_SHORT).show();
            loadMovies();
        });

        lvMovies.setOnItemLongClickListener((parent, view, position, id) -> {
            if (position < currentMovies.size()) {
                Movie selectedMovie = currentMovies.get(position);
                db.movieDao().delete(selectedMovie);

                Toast.makeText(this, "Movie deleted", Toast.LENGTH_SHORT).show();
                loadMovies();
            }

            return true;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadMovies();
    }

    private void loadMovies() {
        currentMovies = db.movieDao().getAllMovies();
        showMovies(currentMovies);
    }

    private void showMovies(List<Movie> movies) {
        ArrayList<String> rows = new ArrayList<>();

        for (Movie movie : movies) {
            rows.add(movie.getDisplayText());
        }

        if (rows.isEmpty()) {
            rows.add("No movies yet");
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                rows
        );

        lvMovies.setAdapter(adapter);
    }
}