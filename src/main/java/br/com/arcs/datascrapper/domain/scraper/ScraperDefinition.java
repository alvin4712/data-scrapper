package br.com.arcs.datascrapper.domain.scraper;

public interface ScraperDefinition {
    String name();

    NavigationDefinition navigation();

    ExtractionDefinition extraction();
}
