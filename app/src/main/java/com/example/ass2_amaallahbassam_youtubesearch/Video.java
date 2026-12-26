package com.example.ass2_amaallahbassam_youtubesearch;

public class Video {
    private final String id, thumbnailUrl, title, description, publishedAt, channelTitle;

    public Video(String id, String thumbnailUrl, String title,
                 String description, String publishedAt, String channelTitle) {
        this.id = id;
        this.thumbnailUrl = thumbnailUrl;
        this.title = title;
        this.description = description;
        this.publishedAt = publishedAt;
        this.channelTitle = channelTitle;
    }

    public String getId() {

        return id;
    }
    public String getThumbnailUrl() {
        return thumbnailUrl;
    }
    public String getTitle() {
        return title;
    }
    public String getDescription() {
        return description;
    }
    public String getPublishedAt() {
        return publishedAt;
    }
    public String getChannelTitle() {
        return channelTitle;
    }
}