package com.pipeline;

import java.time.LocalDateTime;

public class Article {
    private String title;
    private String url;
    private LocalDateTime timestamp;

    public Article(String title, String url) {
        this.title = title;
        this.url = url;
        this.timestamp = LocalDateTime.now();
    }

    public String getTitle() {
        return title;
    }

    public String getUrl() {
        return url;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
} 