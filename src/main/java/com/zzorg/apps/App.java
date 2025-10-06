package com.zzorg.apps;

import com.zzorg.apps.infrastructure.config.AppConfig;
import com.zzorg.apps.infrastructure.config.ApplicationProperties;
import com.zzorg.apps.context.AppContext;
import com.zzorg.apps.infrastructure.db.DatabaseConnection;
import com.zzorg.apps.infrastructure.db.FlywayMigration;
import com.zzorg.apps.infrastructure.db.H2Console;
import com.zzorg.apps.web.Server;
import com.zzorg.apps.web.service.PlayerService;
import io.javalin.Javalin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.sql.Connection;


public class App {
    public static void main(String[] args) {

        Logger logger = LoggerFactory.getLogger(App.class);



        AppConfig appConfig = ApplicationProperties.getConfig();
        logger.info("{} Version: {}", appConfig.getAppName(), appConfig.getAppVersion());

        Connection database = DatabaseConnection.getConnection();
        logger.info("Connection with database OK!{}", appConfig.getDbDriver());

        AppContext.init(database);
        logger.info("App context initialized!");

        // Active H2 console
        if(appConfig.isH2_console()) H2Console.main();


        // Auto migrate database
        if(appConfig.isFlyway()) FlywayMigration.migrate();

        Javalin App = Server.getServer();


        PlayerService playerService = AppContext.getInstance().getServiceFactory().getPlayerService();


        Long idDoPlayer = 2L;

       // Item item = Item.createNew("ARMA BRANCA","ARMA",200,new BigDecimal(20),idDoPlayer);

        System.out.println(playerService.findAll());


    }
}
