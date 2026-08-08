package br.com.arcs.datascrapper.application.port;

import br.com.arcs.datascrapper.domain.page.Page;
import br.com.arcs.datascrapper.domain.scraper.NavigationDefinition;

public interface PageLoader {
    Page load(NavigationDefinition navigation);
}
