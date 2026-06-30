package com.example.moviewatchlistapp;

public class MovieValidator {

    public MovieValidator() {
    }

    public String validate(String title, String yearText) {
        if (title == null || title.trim().isEmpty()) {
            return "Please enter movie title";
        }

        if (yearText == null || yearText.trim().isEmpty()) {
            return "Please enter movie year";
        }

        try {
            int year = Integer.parseInt(yearText);

            if (year < 1900 || year > 2030) {
                return "Year must be between 1900 and 2030";
            }

        } catch (NumberFormatException e) {
            return "Year must be a valid number";
        }

        return null;
    }

    public int parseYear(String yearText) {
        return Integer.parseInt(yearText);
    }
}