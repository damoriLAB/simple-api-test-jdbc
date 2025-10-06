package com.zzorg.apps.infrastructure.db;

import org.h2.tools.Server;

import java.sql.SQLException;

public class H2Console {
    public static void main() {
        try {
            Server server = Server.createWebServer("-web","-webAllowOthers", "-webPort", "8082").start();
            System.out.println("H2-CONSOLE IS ACTIVE!");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
