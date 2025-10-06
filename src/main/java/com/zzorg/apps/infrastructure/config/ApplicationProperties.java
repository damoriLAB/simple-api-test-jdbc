package com.zzorg.apps.infrastructure.config;


import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ApplicationProperties {

    private final static String FILE_PATH = "application.properties";
    private static AppConfig appConfig;

    public static AppConfig getConfig() {
        if(appConfig != null) return appConfig;

        Properties properties = new Properties();
        appConfig = new AppConfig();

        try(InputStream input = ApplicationProperties.class.getClassLoader().getResourceAsStream(FILE_PATH)) {
            if(input == null) throw new RuntimeException("File configuration not found " + FILE_PATH);
            properties.load(input);

            appConfig.setAppName(properties.getProperty("app.name"));
            appConfig.setAppVersion(properties.getProperty("app.version"));
            appConfig.setDbDriver(properties.getProperty("db.driver"));
            appConfig.setDbUrl(properties.getProperty("db.url"));
            appConfig.setDbUser(properties.getProperty("db.username"));
            appConfig.setDbPassword(properties.getProperty("db.password"));

            appConfig.setH2_console(Boolean.parseBoolean(properties.getProperty("h2.console.enabled")));
            appConfig.setFlyway(Boolean.parseBoolean(properties.getProperty("flyway.enabled")));

        } catch (IOException e) {
            throw new RuntimeException("Failed to load config file");
        }

        return appConfig;
    }

}
