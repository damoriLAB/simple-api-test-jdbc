package com.zzorg.apps.web.routes;

import com.zzorg.apps.web.controllers.ItemController;
import com.zzorg.apps.web.controllers.PlayerController;
import io.javalin.Javalin;

public class ItemRoute {

    static public void load (Javalin server, String path){
        server.get(path +"/home", PlayerController.home);
        server.get(path +"/find/{id}", ItemController.showById);
        server.get(path+"/all", ItemController.showAll);
    }
}
