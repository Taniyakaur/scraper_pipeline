package com.pipeline;

public class App {
    public static void main(String[] args) {
        Scraper scraper = new Scraper();
        DatabaseManager dbManager = new DatabaseManager();
        Scheduler scheduler = new Scheduler(scraper, dbManager);
        Exporter exporter = new Exporter(dbManager);

        if (args.length > 0 && "--export".equals(args[0])) {
            exporter.exportToJson("output.json");
        } else {
            scheduler.start();
            System.out.println("Scraper pipeline is running...");
        }
    }
}