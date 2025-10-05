package com.zzorg.apps.repository;

import com.zzorg.apps.db.DatabaseConnection;

import java.sql.Connection;

public class RepositoryFactory {
    static private final Connection connection = DatabaseConnection.getConnection();

    static private PlayerRepository playerRepository;

    public static PlayerRepository playerRepository(){
        if(playerRepository != null) return playerRepository;
        playerRepository = new PlayerDAO(connection, "player");
        return playerRepository;
    }
}
