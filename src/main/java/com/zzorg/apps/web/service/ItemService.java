package com.zzorg.apps.web.service;

import com.zzorg.apps.domain.entity.Item;
import com.zzorg.apps.domain.exception.BusinessException;
import com.zzorg.apps.domain.repository.ItemRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class ItemService {

    private final ItemRepository repository;

    public Item create(Item item){
            return repository.save(item);
    }

    public Optional<Item> findById(Long id){
        return repository.findById(id);
    }

    public Optional<Item> Update(Item item){
        Optional<Item> optFoundPlayer = repository.findById(item.getId());
        if(optFoundPlayer.isEmpty()) throw new BusinessException("Item not found");

        Item itemFound = optFoundPlayer.get();
        item.replaceNullAttribute(itemFound);

        return repository.update(item);

    }

    public void deleteById(Long id){
        repository.deleteById(id);

    }

    public List<Item> findAll(){
        return repository.findAll();
    }

}
