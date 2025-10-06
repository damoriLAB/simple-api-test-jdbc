package com.zzorg.apps.context;

import com.zzorg.apps.domain.repository.DAO.ItemDAO;
import com.zzorg.apps.domain.repository.DAO.PlayerDAO;
import com.zzorg.apps.domain.repository.ItemRepository;
import com.zzorg.apps.domain.repository.PlayerRepository;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.sql.Connection;
@RequiredArgsConstructor
@Setter
public class RepositoryFactory {
     private final Connection connection;

     private PlayerRepository playerRepository;
     private ItemRepository itemRepository;

    public PlayerRepository getPlayerRepository() {
        if(playerRepository == null) playerRepository = new PlayerDAO(this,connection,"player");
        return playerRepository;
    }

    public ItemRepository getItemRepository() {
        if(itemRepository == null) itemRepository =  new ItemDAO(this,connection,"item");
        return itemRepository;
    }
}
