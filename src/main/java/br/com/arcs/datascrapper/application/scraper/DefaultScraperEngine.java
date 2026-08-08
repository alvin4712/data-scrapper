package br.com.arcs.datascrapper.application.scraper;

import br.com.arcs.datascrapper.application.port.DocumentExtractor;
import br.com.arcs.datascrapper.application.port.PageLoader;
import br.com.arcs.datascrapper.domain.result.ScraperResult;
import br.com.arcs.datascrapper.domain.scraper.ScraperDefinition;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DefaultScraperEngine implements ScraperEngine {
    private final PageLoader pageLoader;
    private final DocumentExtractor documentExtractor;

    @Override
    public ScraperResult execute(ScraperDefinition definition) {
        var page = pageLoader.load(definition.navigation());
        return documentExtractor.extract(page, definition.extraction());
    }

}
