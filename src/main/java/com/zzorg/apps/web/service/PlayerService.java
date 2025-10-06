package com.zzorg.apps.web.service;

import com.zzorg.apps.domain.entity.Player;
import com.zzorg.apps.infrastructure.exception.DatabaseException;
import com.zzorg.apps.domain.exception.BusinessException;
import com.zzorg.apps.domain.repository.PlayerRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;


@RequiredArgsConstructor
public class PlayerService {

    private final PlayerRepository playerRepository;

    public Player create(Player player){
        try {
            return playerRepository.save(player);

        } catch (DatabaseException e) {
            // Logic wrong ?
            throw new BusinessException(e);
        }

    }

    public Optional<Player> findById(Long id){
        return playerRepository.findById(id);
    }

    public Optional<Player> Update(Player player){
        Optional<Player> optFoundPlayer = playerRepository.findById(player.getId());
        if(optFoundPlayer.isEmpty()) throw new BusinessException("Player not found");

        Player foundPlayer = optFoundPlayer.get();
        player.replaceNullAttribute(foundPlayer);

        return playerRepository.update(player);

    }

    public void deleteById(Long id){
        playerRepository.deleteById(id);

    }

    public List<Player> findAll(){
        return playerRepository.findAll();
    }

}
