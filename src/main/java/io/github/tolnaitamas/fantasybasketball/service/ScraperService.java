package io.github.tolnaitamas.fantasybasketball.service;

import org.jsoup.nodes.Element;

/**
 * Service interface for web scraping operations.
 * This service is responsible for fetching, parsing, and processing
 * basketball statistics from external HTML sources.
 */
public interface ScraperService {

    /**
     * Initiates the web scraping process to fetch the latest basketball statistics.
     * This method typically connects to a predefined external website, retrieves
     * the most recent game data for players, and updates the application's database.
     */
    void scrapeLatestStats();

    /**
     * Extracts and parses a specific integer statistic from a given HTML table row.
     *
     * @param row         the Jsoup {@link Element} representing a single row of data
     * (e.g., a specific player's stat line for a game)
     * @param dataStatStr the attribute value or specific identifier for the statistic
     * to be extracted (e.g., "pts" for points, "ast" for assists)
     * @return the parsed integer value of the requested statistic. Returns a default
     * value (usually 0) if the data is missing or cannot be parsed.
     */
    int parseStat(Element row, String dataStatStr);
}