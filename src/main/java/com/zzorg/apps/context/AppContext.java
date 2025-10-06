package com.zzorg.apps.context;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.sql.Connection;

@Getter
@RequiredArgsConstructor
public class AppContext {
    private static AppContext instance;
    private final Connection conn;

    private ServiceFactory serviceFactory;
    private RepositoryFactory repositoryFactory;


    public static void init(Connection database) {
        if (instance == null) {
            instance = new AppContext(database);
            instance.repositoryFactory = new RepositoryFactory(database);
            instance.serviceFactory = new ServiceFactory(instance.repositoryFactory);
        };
    }

    public static AppContext getInstance() {
        if (instance == null) throw new IllegalStateException("AppContext not initialized");
        return instance;
    }




}
