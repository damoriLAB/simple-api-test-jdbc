package com.zzorg.apps;

import com.zzorg.apps.config.AppConfig;
import com.zzorg.apps.config.ApplicationProperties;
import com.zzorg.apps.db.DatabaseConnection;
import com.zzorg.apps.db.FlywayMigration;
import com.zzorg.apps.db.H2Console;
import com.zzorg.apps.exception.DatabaseException;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {

        AppConfig appConfig = ApplicationProperties.getConfig();
        System.out.println(appConfig.getAppName() + " Version: " + appConfig.getAppVersion());


        Connection database = DatabaseConnection.getConnection();
        System.out.println("Connection with database OK!");



        // Active H2 console
        if(appConfig.isH2_console()) H2Console.main();


        // Auto migrate database
        if(appConfig.isFlyway()) FlywayMigration.migrate();


        while (true){
            //System.out.println("Server running");
        }
    }
}
