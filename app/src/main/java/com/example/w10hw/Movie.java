package com.example.w10hw;
public class Movie {

    private String title;
    private Integer year;
    private String genre;
    private String posterResource;

    public Movie(String title, Integer year, String genre, String posterResource) {
        this.title = (title != null && !title.isEmpty()) ? title : "Unknown Title";
        this.year = (year != null && year > 1800 && year <= 2100) ? year : null;
        this.genre = (genre != null && !genre.isEmpty()) ? genre : "Unknown Genre";
        this.posterResource = posterResource; // Can be null; handled in adapter
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title != null && !title.isEmpty()) {
            this.title = title;
        }
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        if (year != null && year > 1800 && year <= 2100) {
            this.year = year;
        }
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if (genre != null && !genre.isEmpty()) {
            this.genre = genre;
        }
    }

    public String getPosterResource() {
        return posterResource;
    }

    public void setPosterResource(String posterResource) {
        this.posterResource = posterResource;
    }
}