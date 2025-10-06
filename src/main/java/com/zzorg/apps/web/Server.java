package com.zzorg.apps.web;

import com.zzorg.apps.web.config.JsonConfig;
import com.zzorg.apps.web.routes.RoutesRegister;
import io.javalin.Javalin;
import io.javalin.json.JavalinJackson;

public class Server {

    private static  Javalin server;

    public static Javalin getServer() {
        if(server != null) return server;

        server = Javalin.create(config -> {
            config.jsonMapper(new JavalinJackson(JsonConfig.get(), true));
        });




        server.get("/", ctx -> ctx.result("SERVER JAVALIN"))
                .start(7070);

        RoutesRegister.load(server);


        return server;
    }
}
