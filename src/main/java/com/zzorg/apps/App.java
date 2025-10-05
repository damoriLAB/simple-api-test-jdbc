package com.zzorg.apps;

import com.zzorg.apps.config.AppConfig;
import com.zzorg.apps.config.ApplicationProperties;
import com.zzorg.apps.db.DatabaseConnection;
import com.zzorg.apps.db.FlywayMigration;
import com.zzorg.apps.db.H2Console;
import com.zzorg.apps.entity.Player;
import com.zzorg.apps.exception.DatabaseException;
import com.zzorg.apps.httpServer.ServerJavalin;
import com.zzorg.apps.service.PlayerService;
import io.javalin.Javalin;

import java.math.BigDecimal;
import java.sql.Connection;
import java.util.List;
import java.util.Optional;


public class App {
    public static void main(String[] args) {

        Javalin App = ServerJavalin.getServer();

        AppConfig appConfig = ApplicationProperties.getConfig();
        System.out.println(appConfig.getAppName() + " Version: " + appConfig.getAppVersion());


        Connection database = DatabaseConnection.getConnection();
        System.out.println("Connection with database OK!");



        // Active H2 console
        if(appConfig.isH2_console()) H2Console.main();


        // Auto migrate database
        if(appConfig.isFlyway()) FlywayMigration.migrate();

        PlayerService playerService = new PlayerService();

        List<Player> listOfPlayer = playerService.findAll();

        listOfPlayer
                .forEach(System.out::println);


    }
}
