package com.zzorg.apps.infrastructure.db;

import com.zzorg.apps.infrastructure.config.AppConfig;
import com.zzorg.apps.infrastructure.config.ApplicationProperties;
import org.flywaydb.core.Flyway;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FlywayMigration {

    public static void migrate(){

        Logger logger = LoggerFactory.getLogger(FlywayMigration.class);
        AppConfig appConfig = ApplicationProperties.getConfig();

        String URL = appConfig.getDbUrl();
        String USER = appConfig.getDbUser();
        String PASS = appConfig.getDbPassword();

        Flyway flyway = Flyway.configure()
                .dataSource(URL, USER, PASS)
                .load();

        flyway.migrate();
        logger.info("Flyway Database migration called");
    }
}
