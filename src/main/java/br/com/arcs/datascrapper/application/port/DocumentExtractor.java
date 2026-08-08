package br.com.arcs.datascrapper.application.port;

import br.com.arcs.datascrapper.domain.page.Page;
import br.com.arcs.datascrapper.domain.result.ScraperResult;
import br.com.arcs.datascrapper.domain.scraper.ExtractionDefinition;

public interface DocumentExtractor {
    ScraperResult extract(Page page, ExtractionDefinition definition);
}
