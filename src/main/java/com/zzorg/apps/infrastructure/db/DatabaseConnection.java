package com.zzorg.apps.infrastructure.db;

import com.zzorg.apps.infrastructure.exception.DatabaseException;
import com.zzorg.apps.infrastructure.config.AppConfig;
import com.zzorg.apps.infrastructure.config.ApplicationProperties;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private final static AppConfig appConfig = ApplicationProperties.getConfig();
    private final static String URL = appConfig.getDbUrl();
    private final static String USERNAME = appConfig.getDbUser();
    private final static String PASSWORD = appConfig.getDbPassword();
    private static Connection connection;

    public static Connection getConnection() {
        if (connection != null) return connection;
        try {
            connection = DriverManager.getConnection(URL,USERNAME, PASSWORD);
            return connection;
        } catch (SQLException e) {
            throw new DatabaseException(e);
        }

    }

    public static void closeConnection(){
        if(connection == null) return ;

        try {
            connection.close();
        } catch (SQLException e) {
            throw new DatabaseException(e);
        }
        connection = null;
    }

}
