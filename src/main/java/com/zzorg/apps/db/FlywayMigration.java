package com.zzorg.apps.db;

import com.zzorg.apps.config.AppConfig;
import com.zzorg.apps.config.ApplicationProperties;
import org.flywaydb.core.Flyway;

public class FlywayMigration {

    public static void migrate(){

        AppConfig appConfig = ApplicationProperties.getConfig();

        String URL = appConfig.getDbUrl();
        String USER = appConfig.getDbUser();
        String PASS = appConfig.getDbPassword();

        Flyway flyway = Flyway.configure()
                .dataSource(URL, USER, PASS)
                .load();

        flyway.migrate();
    }
}
