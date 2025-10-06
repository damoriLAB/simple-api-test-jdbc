package com.zzorg.apps.web.routes;

import com.zzorg.apps.web.controllers.PlayerController;
import io.javalin.Javalin;


public class PlayerRoute {

    static public void load (Javalin server, String path){
        server.post(path+"/create", PlayerController.create);
        server.get(path +"/home", PlayerController.home);
        server.get(path +"/find/{id}", PlayerController.showById);
        server.get(path+"/all", PlayerController.showAll);
        server.delete(path + "/delete/{id}", PlayerController.deleteById);
    }

}
