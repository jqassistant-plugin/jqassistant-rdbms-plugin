package org.jqassistant.plugin.rdbms.impl.scanner;

import schemacrawler.schemacrawler.IncludeAll;
import schemacrawler.schemacrawler.SchemaCrawlerOptionsBuilder;

/**
 * The bundled drivers (i.e. database plugins) provided by schema crawler.
 * <p>
 * Since SchemaCrawler 14 the database plugin is selected automatically from the connection, the bundled driver only contributes driver specific
 * options.
 */
public enum BundledDriver {

    Sybaseiq,
    Sqlserver,
    Sqlite,
    Postgresql,
    Oracle {
        @Override
        public void configure(SchemaCrawlerOptionsBuilder optionsBuilder) {
            optionsBuilder.includeSequences(new IncludeAll());
        }
    },
    Mysql,
    Hsqldb {
        @Override
        public void configure(SchemaCrawlerOptionsBuilder optionsBuilder) {
            optionsBuilder.includeSequences(new IncludeAll());
        }
    },
    Derby,
    Db2;

    /**
     * Apply the driver specific options.
     *
     * @param optionsBuilder
     *            The {@link SchemaCrawlerOptionsBuilder}.
     */
    public void configure(SchemaCrawlerOptionsBuilder optionsBuilder) {
    }
}
