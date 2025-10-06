package com.zzorg.apps.web.routes;

import io.javalin.Javalin;

public class RoutesRegister {

    public static void load(Javalin server ){

        PlayerRoute.load(server,"/player");
        ItemRoute.load(server, "/item");

    }
}
