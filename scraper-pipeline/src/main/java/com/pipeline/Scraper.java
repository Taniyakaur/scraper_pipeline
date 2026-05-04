package com.pipeline;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Scraper {
    private static final String HN_URL = "https://news.ycombinator.com/";
    private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/85.0.4183.121 Safari/537.36";

    public List<Article> scrapeTopStories() {
        List<Article> articles = new ArrayList<>();
        try {
            Document doc = Jsoup.connect(HN_URL).userAgent(USER_AGENT).get();
            Elements storyElements = doc.select(".athing");

            for (Element story : storyElements) {
                String title = story.select(".storylink").text();
                String url = story.select(".storylink").attr("href");
                articles.add(new Article(title, url));
            }
        } catch (IOException e) {
            System.err.println("Error fetching top stories: " + e.getMessage());
        }
        return articles;
    }
}