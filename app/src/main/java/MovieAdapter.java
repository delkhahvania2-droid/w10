package com.example.w10hw;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieViewHolder> {

    private List<Movie> movies;

    public MovieAdapter(List<Movie> movies) {
        this.movies = movies;
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Context ctx = parent.getContext();

        // card container
        LinearLayout card = new LinearLayout(ctx);
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setBackgroundColor(Color.WHITE);
        card.setPadding(12, 12, 12, 12);

        RecyclerView.LayoutParams cardParams = new RecyclerView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        cardParams.setMargins(8, 8, 8, 8);
        card.setLayoutParams(cardParams);
        card.setElevation(8f);

        // poster image
        ImageView posterImageView = new ImageView(ctx);
        LinearLayout.LayoutParams posterParams = new LinearLayout.LayoutParams(80, 110);
        posterImageView.setLayoutParams(posterParams);
        posterImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        posterImageView.setBackgroundColor(Color.parseColor("#BDBDBD"));

        // text column
        LinearLayout textColumn = new LinearLayout(ctx);
        textColumn.setOrientation(LinearLayout.VERTICAL);
        textColumn.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout.LayoutParams textParams = new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        textParams.setMarginStart(12);
        textColumn.setLayoutParams(textParams);

        // title
        TextView titleTextView = new TextView(ctx);
        titleTextView.setTextSize(18f);
        titleTextView.setTypeface(null, Typeface.BOLD);
        titleTextView.setTextColor(Color.parseColor("#212121"));

        // year
        TextView yearTextView = new TextView(ctx);
        yearTextView.setTextSize(14f);
        yearTextView.setTextColor(Color.parseColor("#757575"));
        LinearLayout.LayoutParams yearParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        yearParams.topMargin = 4;
        yearTextView.setLayoutParams(yearParams);

        // genre
        TextView genreTextView = new TextView(ctx);
        genreTextView.setTextSize(14f);
        genreTextView.setTextColor(Color.parseColor("#757575"));
        LinearLayout.LayoutParams genreParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        genreParams.topMargin = 4;
        genreTextView.setLayoutParams(genreParams);

        // put everything together
        textColumn.addView(titleTextView);
        textColumn.addView(yearTextView);
        textColumn.addView(genreTextView);
        card.addView(posterImageView);
        card.addView(textColumn);

        // assign views to holder
        MovieViewHolder holder = new MovieViewHolder(card);
        holder.posterImageView = posterImageView;
        holder.titleTextView   = titleTextView;
        holder.yearTextView    = yearTextView;
        holder.genreTextView   = genreTextView;

        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        // binding logic is now inside the ViewHolder
        holder.bind(movies.get(position));
    }

    @Override
    public int getItemCount() {
        return (movies != null) ? movies.size() : 0;
    }

    public void updateMovies(List<Movie> movies) {
        this.movies = movies;
        notifyDataSetChanged();
    }
}