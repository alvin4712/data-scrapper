package br.com.arcs.datascrapper.application.scraper;

import br.com.arcs.datascrapper.domain.result.ScraperResult;
import br.com.arcs.datascrapper.domain.scraper.ScraperDefinition;

public interface ScraperEngine {
    ScraperResult execute(ScraperDefinition definition);
}
