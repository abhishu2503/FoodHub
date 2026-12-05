package com.foodhub.config;

import com.zaxxer.hikari.HikariDataSource;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import javax.sql.DataSource;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

@Configuration
@ConditionalOnProperty(name = "DATABASE_URL")
public class RenderDatabaseConfiguration {

    @Bean
    DataSource renderDataSource(Environment environment) {
        String databaseUrl = environment.getRequiredProperty("DATABASE_URL");
        URI uri;
        try {
            uri = URI.create(databaseUrl);
        } catch (IllegalArgumentException exception) {
            throw new IllegalStateException("DATABASE_URL must be a valid PostgreSQL connection URI.");
        }

        if (!("postgres".equalsIgnoreCase(uri.getScheme())
                || "postgresql".equalsIgnoreCase(uri.getScheme()))
                || uri.getHost() == null
                || uri.getRawPath() == null
                || uri.getRawPath().length() < 2) {
            throw new IllegalStateException("DATABASE_URL must be a Render PostgreSQL connection URI.");
        }

        String host = uri.getHost();
        if (host.indexOf(':') >= 0) {
            host = "[" + host + "]";
        }
        int port = uri.getPort() == -1 ? 5432 : uri.getPort();
        String jdbcUrl = "jdbc:postgresql://" + host + ":" + port + uri.getRawPath();
        if (uri.getRawQuery() != null) {
            jdbcUrl += "?" + uri.getRawQuery();
        }

        DataSourceBuilder<?> builder = DataSourceBuilder.create()
                .type(HikariDataSource.class)
                .driverClassName("org.postgresql.Driver")
                .url(jdbcUrl);

        String userInfo = uri.getRawUserInfo();
        if (userInfo != null) {
            int separator = userInfo.indexOf(':');
            if (separator < 0) {
                throw new IllegalStateException("DATABASE_URL must include PostgreSQL username and password.");
            }
            builder.username(decode(userInfo.substring(0, separator)))
                    .password(decode(userInfo.substring(separator + 1)));
        }

        return builder.build();
    }

    private static String decode(String value) {
        return URLDecoder.decode(value.replace("+", "%2B"), StandardCharsets.UTF_8);
    }
}
