# scraper-pipeline

A Java-based web scraping pipeline that collects, stores, and exports article data. Built with Jsoup for HTML parsing, SQLite for local storage, and Jackson for JSON serialization.

## Project Structure

```
com.pipeline
├── Main.java          # Entry point
├── App.java           # Application bootstrap
├── Scraper.java       # HTML fetching and parsing
├── Article.java       # Data model for scraped articles
├── DatabaseManager.java # SQLite persistence layer
├── Exporter.java      # JSON export functionality
└── Scheduler.java     # Task scheduling
```

## Dependencies

| Library | Version | Purpose |
|---|---|---|
| Jsoup | 1.15.4 | HTML parsing & scraping |
| SQLite JDBC | 3.36.0.3 | Local database storage |
| Jackson Databind | 2.15.2 | JSON serialization |
| JUnit | 4.11 | Unit testing |

## Prerequisites

- Java 8+
- Maven 3.x

## Build & Run

```bash
# Clone the repository
git clone https://github.com/taniyakaur/scraper-pipeline.git
cd scraper-pipeline

# Build the project
mvn clean install

# Run the application
mvn exec:java -Dexec.mainClass="com.pipeline.Main"
```

## Running Tests

```bash
mvn test
```

### Test Results

```
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
```

| Test | Description |
|---|---|
| `shouldAnswerWithTrue` | Baseline sanity check |
| `testScraperParsesValidHtml` | Verifies scraper correctly parses valid HTML input |
| `testScraperHandlesEmptyHtml` | Verifies scraper handles empty HTML gracefully |
| `testArticleStoresDataCorrectly` | Verifies Article model stores fields correctly |

## Author

Taniya Kaur
[![Architecture diagram of taniyakaur/scraper_pipeline](https://gitdiagram.com/taniyakaur/scraper_pipeline/diagram.png)](https://gitdiagram.com/taniyakaur/scraper_pipeline?utm_source=readme&utm_medium=picture)
