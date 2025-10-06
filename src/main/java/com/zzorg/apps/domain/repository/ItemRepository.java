package com.zzorg.apps.domain.repository;

import com.zzorg.apps.domain.entity.Item;

import java.util.List;

public interface ItemRepository extends Repository<Item>{

    public List<Item> findItemsByPlayerId(Long id);

}
