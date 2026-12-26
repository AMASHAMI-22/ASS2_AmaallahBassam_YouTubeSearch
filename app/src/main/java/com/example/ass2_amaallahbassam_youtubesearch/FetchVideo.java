package com.example.ass2_amaallahbassam_youtubesearch;
import com.example.ass2_amaallahbassam_youtubesearch.BuildConfig;
import android.os.AsyncTask;
import android.view.View;

import com.example.ass2_amaallahbassam_youtubesearch.databinding.ActivityMainBinding;
import com.google.android.material.snackbar.Snackbar;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class FetchVideo extends AsyncTask<String, Void, String> {

    private static final String BASE_URL = "https://www.googleapis.com/youtube/v3/search";

    private final OkHttpClient client = new OkHttpClient();
    private final ActivityMainBinding binding;

    public FetchVideo(ActivityMainBinding binding) {
        this.binding = binding;
    }

    @Override
    protected void onPreExecute() {
        super.onPreExecute();
        binding.progressBar.setVisibility(View.VISIBLE);
    }

    @Override
    protected String doInBackground(String... strings) {
        HttpUrl.Builder builder = HttpUrl.parse(BASE_URL).newBuilder();
        builder.addQueryParameter("part", "snippet")
                .addQueryParameter("type", "video")
                .addQueryParameter("q", strings[0])
                .addQueryParameter("maxResults", "10")
                .addQueryParameter("key", BuildConfig.YOUTUBE_API_KEY);

        Request request = new Request.Builder().url(builder.build()).build();

        try (Response response = client.newCall(request).execute()) {
            return response.body().string();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    protected void onPostExecute(String result) {
        super.onPostExecute(result);
        binding.progressBar.setVisibility(View.INVISIBLE);


        if (result == null) {
            showMessage("Network failure. Please try again.");
            return;
        }

        try {
            JSONObject json = new JSONObject(result);

            if (json.has("error")) {
                JSONObject error = json.getJSONObject("error");
                int code = error.optInt("code");
                String msg = error.optString("message", "Unknown error");
                if (code == 400 || code == 403) {
                    showMessage("Invalid or missing API key: " + msg);
                } else {
                    showMessage("Error " + code + ": " + msg);
                }
                return;
            }

            JSONArray items = json.optJSONArray("items");
            List<Video> videoList = new ArrayList<>();

            if (items != null) {
                for (int i = 0; i < items.length(); i++) {
                    JSONObject item = items.getJSONObject(i);
                    JSONObject snippet = item.optJSONObject("snippet");
                    if (snippet == null) continue;

                    JSONObject idObj = item.optJSONObject("id");
                    String videoId = idObj != null ? idObj.optString("videoId") : "";

                    JSONObject thumbs = snippet.optJSONObject("thumbnails");
                    String thumbUrl = "";
                    if (thumbs != null && thumbs.optJSONObject("medium") != null) {
                        thumbUrl = thumbs.getJSONObject("medium").optString("url");
                    }

                    videoList.add(new Video(
                            videoId,
                            thumbUrl,
                            snippet.optString("title"),
                            snippet.optString("description"),
                            snippet.optString("publishedAt"),
                            snippet.optString("channelTitle")
                    ));
                }
            }

            if (videoList.isEmpty()) {
                binding.recyclerView.setAdapter(null);
                showMessage("No Results Found!");
            } else {
                binding.recyclerView.setAdapter(new VideoListAdapter(videoList));
            }

        } catch (Exception e) {
            e.printStackTrace();
            showMessage("Unexpected response from server.");
        }
    }

    private void showMessage(String message) {
        Snackbar.make(binding.searchButton, message, Snackbar.LENGTH_LONG).show();
    }
}