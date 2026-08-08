package br.com.arcs.datascrapper.domain.scraper;

import java.nio.channels.Selector;
import java.util.List;

public interface ExtractionNode {
    String name();

    Selector selector();

    Cardinality cardinality();

    ExtractionStrategy strategy();

    List<ExtractionNode> children();
}
