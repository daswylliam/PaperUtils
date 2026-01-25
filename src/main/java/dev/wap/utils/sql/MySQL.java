package dev.wap.utils.sql;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class MySQL {

    private HikariDataSource dataSource;
    private final Logger logger;

    private final String host;
    private final int port;
    private final String database;
    private final String user;
    private final String password;
    private final HikariConfig config;

    public MySQL(String host, int port, String database, String user, String passwort, Logger logger, HikariConfig config) {
        this.host = host;
        this.port = port;
        this.database = database;
        this.user = user;
        this.password = passwort;
        this.logger = logger;
        this.config = config;
        connect();
    }

    public void connect() {
        // JDBC URL Aufbau
        config.setJdbcUrl("jdbc:mysql://" + host + ":" + port + "/" + database);
        config.setUsername(user);
        config.setPassword(password);

        try {
            this.dataSource = new HikariDataSource(config);
        } catch (Exception e) {
            logger.log(Level.WARNING, "Fehler beim Starten des HikariCP Pools!", e);
        }
    }

    public void disconnect() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
        }
    }

    public Connection getConnection() throws SQLException {
        if (dataSource == null) {
            throw new SQLException("DataSource ist nicht initialisiert.");
        }
        return dataSource.getConnection();
    }
}