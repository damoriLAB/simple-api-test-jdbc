package com.zzorg.apps.httpServer;

import io.javalin.Javalin;

public class ServerJavalin {

    private static  Javalin httpServer;

    public static Javalin getServer() {
        if(httpServer != null) return httpServer;

        httpServer = Javalin.create(/*config*/)
                .get("/", ctx -> ctx.result("SERVER JAVALIN"))
                .start(7070);

        return httpServer;
    }
}
