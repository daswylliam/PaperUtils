package dev.wap.utils.sql;

import com.zaxxer.hikari.HikariConfig;

public class HikariUtils {

    public static HikariConfig getDefaultConfig(String prefix, int minimumIdle, int maximumPoolSize) {
        HikariConfig config = new HikariConfig();

        config.setDriverClassName("com.mysql.cj.jdbc.Driver");
        config.setPoolName(prefix);
        // JDBC URL Aufbau

        // Performance & Stabilität (Wichtig für 2026)
        config.addDataSourceProperty("cachePrepStmts", "true");
        config.addDataSourceProperty("prepStmtCacheSize", "250");
        config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");
        config.addDataSourceProperty("useServerPrepStmts", "true");

        // Timeout-Prävention
        config.setMaxLifetime(1800000); // 30 Minuten
        config.setIdleTimeout(600000);  // 10 Minuten
        config.setMinimumIdle(minimumIdle);       // Mindestens 2 Verbindungen offen halten
        config.setMaximumPoolSize(maximumPoolSize);  // Maximal 10 Verbindungen gleichzeitig
        return config;
    }

}
