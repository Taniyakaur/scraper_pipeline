package com.pipeline;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class Exporter {
    private final DatabaseManager dbManager;

    public Exporter(DatabaseManager dbManager) {
        this.dbManager = dbManager;
    }

    public void exportToJson(String fileName) {
        List<Article> articles = dbManager.fetchAllArticles();
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.writeValue(new File(fileName), articles);
            System.out.println("Exported " + articles.size() + " articles to " + fileName);
        } catch (IOException e) {
            System.err.println("Error exporting to JSON: " + e.getMessage());
        }
    }
}
