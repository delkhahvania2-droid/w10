package com.example.w10hw;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

// sets up RecyclerView and loads movie data
public class MainActivity extends AppCompatActivity {

    private RecyclerView movieRecyclerView;
    private com.example.w10hw.MovieAdapter adapter;
    private List<Movie> movies;
    private TextView errorTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // root layout
        LinearLayout rootLayout = new LinearLayout(this);
        rootLayout.setOrientation(LinearLayout.VERTICAL);
        rootLayout.setBackgroundColor(Color.parseColor("#F0F0F0"));
        rootLayout.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.MATCH_PARENT));

        // title bar
        TextView toolbar = new TextView(this);
        toolbar.setText("Movie List");
        toolbar.setTextSize(22f);
        toolbar.setTypeface(null, Typeface.BOLD);
        toolbar.setTextColor(Color.WHITE);
        toolbar.setBackgroundColor(Color.parseColor("#3F51B5"));
        toolbar.setPadding(16, 16, 16, 16);
        toolbar.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));

        // error view
        errorTextView = new TextView(this);
        errorTextView.setTextColor(Color.parseColor("#D32F2F"));
        errorTextView.setTextSize(16f);
        errorTextView.setPadding(16, 16, 16, 16);
        errorTextView.setVisibility(View.GONE);
        errorTextView.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));

        // recycler view
        movieRecyclerView = new RecyclerView(this);
        movieRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        movieRecyclerView.setPadding(8, 8, 8, 8);
        movieRecyclerView.setClipToPadding(false);
        LinearLayout.LayoutParams rvParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f);
        movieRecyclerView.setLayoutParams(rvParams);

        // assemble all views
        rootLayout.addView(toolbar);
        rootLayout.addView(errorTextView);
        rootLayout.addView(movieRecyclerView);
        setContentView(rootLayout);

        setupRecyclerView();
        loadMovieData();
    }

    // set layout manager
    private void setupRecyclerView() {
        movieRecyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    // load movies from JSON, show error if failed
    private void loadMovieData() {
        try {
            movies = JsonUtils.loadMoviesFromJson(this);

            if (movies.isEmpty()) {
                showError("No movies found. Please check the data file.");
                return;
            }

            // hide error, show list
            errorTextView.setVisibility(View.GONE);
            movieRecyclerView.setVisibility(View.VISIBLE);

            adapter = new com.example.w10hw.MovieAdapter(movies);
            movieRecyclerView.setAdapter(adapter);

        } catch (Exception e) {
            // catch unexpected runtime exceptions
            showError("Unexpected error loading movies: " + e.getMessage());
        }
    }

    // show user-friendly error
    private void showError(String message) {
        movieRecyclerView.setVisibility(View.GONE);
        errorTextView.setVisibility(View.VISIBLE);
        errorTextView.setText(message);
    }
}