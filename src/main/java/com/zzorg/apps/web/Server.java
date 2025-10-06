package com.zzorg.apps.web;

import com.zzorg.apps.web.routes.RoutesRegister;
import io.javalin.Javalin;

public class Server {

    private static  Javalin server;

    public static Javalin getServer() {
        if(server != null) return server;

        server = Javalin.create(/*config*/)
                .get("/", ctx -> ctx.result("SERVER JAVALIN"))
                .start(7070);

        RoutesRegister.load(server);


        return server;
    }
}
