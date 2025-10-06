package com.zzorg.apps.web.controllers;


import com.zzorg.apps.context.AppContext;
import com.zzorg.apps.domain.entity.Player;
import com.zzorg.apps.web.DTO.request.PlayerRequest;
import com.zzorg.apps.web.service.PlayerService;
import io.javalin.http.Handler;


import java.util.Optional;

public class PlayerController {

    static  PlayerService playerService = AppContext.getInstance().getServiceFactory().getPlayerService();

    public static Handler home = context -> {
        context.result("home player");

    };

    public static Handler create = context -> {

        PlayerRequest pl = context.bodyAsClass(PlayerRequest.class);
        Player newPlayer = playerService.create(Player.newPlayer(pl.name()));
        context.json(newPlayer);
    };

    public static Handler showAll = context -> {
        context.json(playerService.findAll());

    };

    public static Handler showById = context -> {
        String idParam = context.pathParam("id");
        Long id = null;

        try {
            id = Long.parseLong(idParam);
        } catch (NumberFormatException e) {
            context.status(400).result("Invalid ID format");
            return;
        }

        Optional.of(id)
                .map(playerService::findById)
                .ifPresentOrElse( p ->
                        context.json(p.get()),
                        () -> context.redirect("/error")
                );

    };

    public static Handler deleteById = context -> {
        Long id = context.pathParamAsClass("id", Long.class).get();
        playerService.deleteById(id);
        context.json(id);

    };

}
