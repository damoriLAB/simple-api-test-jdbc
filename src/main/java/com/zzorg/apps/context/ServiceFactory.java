package com.zzorg.apps.context;

import com.zzorg.apps.web.service.ItemService;
import com.zzorg.apps.web.service.PlayerService;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@RequiredArgsConstructor
@Setter
public class ServiceFactory {

    private  final RepositoryFactory repositoryFactory;

    private PlayerService playerService;
    private ItemService itemService;



    public PlayerService getPlayerService() {
        if(playerService == null) playerService = new PlayerService(repositoryFactory.getPlayerRepository());
        return playerService;
    }

    public ItemService getItemService() {
        if(itemService == null) itemService = new ItemService(repositoryFactory.getItemRepository());
        return itemService;
    }
}
