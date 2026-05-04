package com.pipeline;

import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class Scheduler {
    private final Scraper scraper;
    private final DatabaseManager dbManager;

    public Scheduler(Scraper scraper, DatabaseManager dbManager) {
        this.scraper = scraper;
        this.dbManager = dbManager;
    }

    public void start() {
        Timer timer = new Timer(true);
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                List<Article> articles = scraper.scrapeTopStories();
                dbManager.saveArticles(articles);
                System.out.println("Saved " + articles.size() + " new articles.");
            }
        }, 0, 2 * 60 * 60 * 1000); // Every 2 hours
    }
} 