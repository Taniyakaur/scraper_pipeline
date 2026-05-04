package com.pipeline;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:articles.db";

    public DatabaseManager() {
        createTableIfNotExists();
    }

    private void createTableIfNotExists() {
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS articles (" +
                         "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                         "title TEXT NOT NULL, " +
                         "url TEXT UNIQUE NOT NULL, " +
                         "timestamp TEXT NOT NULL)";
            stmt.execute(sql);
        } catch (SQLException e) {
            System.err.println("Error creating table: " + e.getMessage());
        }
    }

    public void saveArticles(List<Article> articles) {
        String sql = "INSERT OR IGNORE INTO articles (title, url, timestamp) VALUES (?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            for (Article article : articles) {
                pstmt.setString(1, article.getTitle());
                pstmt.setString(2, article.getUrl());
                pstmt.setString(3, article.getTimestamp().toString());
                pstmt.addBatch();
            }
            pstmt.executeBatch();
        } catch (SQLException e) {
            System.err.println("Error saving articles: " + e.getMessage());
        }
    }

    public List<Article> fetchAllArticles() {
        List<Article> articles = new ArrayList<>();
        String sql = "SELECT title, url, timestamp FROM articles";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                String title = rs.getString("title");
                String url = rs.getString("url");
                articles.add(new Article(title, url));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching articles: " + e.getMessage());
        }
        return articles;
    }
} 
