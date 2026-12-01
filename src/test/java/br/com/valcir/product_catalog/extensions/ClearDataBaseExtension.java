package br.com.valcir.product_catalog.extensions;

import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;

public class ClearDataBaseExtension implements BeforeEachCallback, AfterEachCallback {

    @Override
    public void beforeEach(ExtensionContext ctx) {
        JdbcTemplate jdbc = jdbc(ctx);
        for (String tabela : tabelas(jdbc)) {
            Long total = jdbc.queryForObject("SELECT count(*) FROM " + tabela, Long.class);
            if (total != 0) {
                throw new IllegalStateException(
                        "Tabela " + tabela + " deveria estar vazia antes do teste");
            }
        }
    }

    @Override
    public void afterEach(ExtensionContext ctx) {
        JdbcTemplate jdbc = jdbc(ctx);
        List<String> tabelas = tabelas(jdbc);
        if (!tabelas.isEmpty()) {
            jdbc.execute("TRUNCATE TABLE " + String.join(", ", tabelas)
                    + " RESTART IDENTITY CASCADE");
        }
    }

    private JdbcTemplate jdbc(ExtensionContext ctx) {
        return SpringExtension.getApplicationContext(ctx).getBean(JdbcTemplate.class);
    }

    private List<String> tabelas(JdbcTemplate jdbc) {
        return jdbc.queryForList("""
        SELECT quote_ident(schemaname) || '.' || quote_ident(tablename)
        FROM pg_tables
        WHERE schemaname NOT IN ('pg_catalog', 'information_schema')
          AND tablename <> 'flyway_schema_history'
        """, String.class);
    }
}
