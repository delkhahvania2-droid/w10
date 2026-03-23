package com.example.w10hw;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

public class MovieViewHolder extends RecyclerView.ViewHolder {

    ImageView posterImageView;
    TextView titleTextView;
    TextView yearTextView;
    TextView genreTextView;

    public MovieViewHolder(View itemView) {
        super(itemView);

    }

    public void bind(Movie movie) {
        titleTextView.setText(movie.getTitle());

        yearTextView.setText(movie.getYear() != null
                ? "Year: " + movie.getYear()
                : "Year: N/A");

        genreTextView.setText("Genre: " + movie.getGenre());

        if (movie.getPosterResource() != null && !movie.getPosterResource().isEmpty()) {
            Context ctx = itemView.getContext();
            int resId = ctx.getResources().getIdentifier(
                    movie.getPosterResource(), "drawable", ctx.getPackageName());
            if (resId != 0) {
                posterImageView.setImageResource(resId);
            } else {
                posterImageView.setImageDrawable(null);
                posterImageView.setBackgroundColor(Color.parseColor("#BDBDBD"));
            }
        } else {
            posterImageView.setImageDrawable(null);
            posterImageView.setBackgroundColor(Color.parseColor("#BDBDBD"));
        }
    }
}