package com.zzorg.apps.web.controllers;

import com.zzorg.apps.context.AppContext;
import com.zzorg.apps.web.service.ItemService;
import io.javalin.http.Handler;

import java.util.Optional;

public class ItemController {

    static  final  ItemService itemService = AppContext.getInstance().getServiceFactory().getItemService();

    public static Handler home = context -> {
        context.result("Item Home");
    };

    public static Handler showAll = context -> {
        context.json(itemService.findAll());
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
                .map(itemService::findById)
                .ifPresentOrElse( p ->
                                context.json(p.get()),
                        () -> context.redirect("/error")
                );

    };


}
