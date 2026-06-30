package com.example.moviewatchlistapp;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class AddMovieActivity extends Activity {

    private EditText etTitle;
    private EditText etYear;
    private EditText etNote;
    private Spinner spGenre;
    private CheckBox cbWatched;
    private RadioGroup rgRating;

    private MovieDatabase db;
    private MovieValidator validator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_movie);

        db = MovieDatabase.getInstance(this);
        validator = new MovieValidator();

        TextView tvIntentInfo = findViewById(R.id.tvIntentInfo);

        etTitle = findViewById(R.id.etTitle);
        etYear = findViewById(R.id.etYear);
        etNote = findViewById(R.id.etNote);
        spGenre = findViewById(R.id.spGenre);
        cbWatched = findViewById(R.id.cbWatched);
        rgRating = findViewById(R.id.rgRating);

        Button btnSaveMovie = findViewById(R.id.btnSaveMovie);
        Button btnBack = findViewById(R.id.btnBack);

        String studentName = getIntent().getStringExtra("studentName");
        int studentNumber = getIntent().getIntExtra("studentNumber", 0);

        tvIntentInfo.setText("Student: " + studentName + " | Number: " + studentNumber);

        String[] genres = {"Action", "Comedy", "Drama", "Horror", "Romance", "Science Fiction", "Other"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                genres
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spGenre.setAdapter(adapter);

        btnSaveMovie.setOnClickListener(v -> saveMovie());

        btnBack.setOnClickListener(v -> finish());
    }

    private void saveMovie() {
        String title = etTitle.getText().toString().trim();
        String yearText = etYear.getText().toString().trim();
        String note = etNote.getText().toString().trim();

        String error = validator.validate(title, yearText);

        if (error != null) {
            Toast.makeText(this, error, Toast.LENGTH_SHORT).show();
            return;
        }

        int year = validator.parseYear(yearText);
        String genre = spGenre.getSelectedItem().toString();
        boolean watched = cbWatched.isChecked();

        int selectedRatingId = rgRating.getCheckedRadioButtonId();
        RadioButton selectedRating = findViewById(selectedRatingId);
        int rating = Integer.parseInt(selectedRating.getText().toString());

        Movie movie = new Movie(
                title,
                genre,
                year,
                rating,
                watched,
                note
        );

        db.movieDao().insert(movie);

        Toast.makeText(this, "Movie saved successfully", Toast.LENGTH_SHORT).show();

        finish();
    }
}