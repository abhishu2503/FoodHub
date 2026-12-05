package com.foodhub.config;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.zaxxer.hikari.HikariDataSource;
import org.junit.jupiter.api.Test;
import org.springframework.mock.env.MockEnvironment;

class RenderDatabaseConfigurationTest {

    private final RenderDatabaseConfiguration configuration = new RenderDatabaseConfiguration();

    @Test
    void convertsRenderPostgresConnectionStringToJdbcConfiguration() {
        MockEnvironment environment = new MockEnvironment()
                .withProperty("DATABASE_URL", "postgres://foodhub:p%40ss+word@db.example.com:5432/foodhub?sslmode=require");

        try (HikariDataSource dataSource =
                (HikariDataSource) configuration.renderDataSource(environment)) {
            assertThat(dataSource.getJdbcUrl())
                    .isEqualTo("jdbc:postgresql://db.example.com:5432/foodhub?sslmode=require");
            assertThat(dataSource.getUsername()).isEqualTo("foodhub");
            assertThat(dataSource.getPassword()).isEqualTo("p@ss+word");
        }
    }

    @Test
    void rejectsNonPostgresConnectionStrings() {
        MockEnvironment environment = new MockEnvironment()
                .withProperty("DATABASE_URL", "mysql://foodhub:secret@db.example.com/foodhub");

        assertThatThrownBy(() -> configuration.renderDataSource(environment))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("DATABASE_URL must be a Render PostgreSQL connection URI.");
    }
}
