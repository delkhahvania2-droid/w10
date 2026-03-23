package com.example.w10hw;

import android.content.Context;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class JsonUtils {

    private static final String TAG = "JsonUtils";


    private static final String JSON_FILE = "movies.json";

    public static List<Movie> loadMoviesFromJson(Context context) {
        List<Movie> movies = new ArrayList<>();

        // Step 1: read the file into a String
        String jsonString = readJsonFromAssets(context);

        if (jsonString == null) {
            Log.e(TAG, "JSON file could not be read.");
            return movies;
        }

        // parse the String into movie objects
        try {
            JSONArray jsonArray = new JSONArray(jsonString);

            for (int i = 0; i < jsonArray.length(); i++) {
                try {
                    JSONObject obj = jsonArray.getJSONObject(i);

                    String title = obj.isNull("title") ? null : obj.optString("title", null);

                    Integer year = null;
                    if (obj.has("year") && !obj.isNull("year")) {
                        try {
                            year = obj.getInt("year");
                        } catch (JSONException e) {
                            Log.w(TAG, "Invalid year at index " + i + ": " + e.getMessage());
                        }
                    }

                    String genre = obj.optString("genre", null);
                    String poster = obj.optString("poster", null);

                    movies.add(new Movie(title, year, genre, poster));

                } catch (JSONException e) {
                    Log.w(TAG, "Skipping invalid entry at index " + i + ": " + e.getMessage());
                }
            }

        } catch (JSONException e) {
            handleJsonException(e);
        }

        return movies;
    }


    private static String readJsonFromAssets(Context context) {
        StringBuilder sb = new StringBuilder();
        try {
            InputStream is = context.getAssets().open(JSON_FILE);
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
            reader.close();
        } catch (IOException e) {
            Log.e(TAG, "File not found: " + JSON_FILE, e);
            return null;
        }
        return sb.toString();
    }

    private static void handleJsonException(Exception e) {
        Log.e(TAG, "JSON parsing error: " + e.getMessage(), e);
    }
}