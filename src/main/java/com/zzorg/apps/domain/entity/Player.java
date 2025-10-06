package com.zzorg.apps.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.zzorg.apps.domain.annotation.PrimaryKey;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
@Getter
@Setter
public class Player {

    @PrimaryKey
    private Long id;

    private BigDecimal cash;

    private Integer level;

    private String name;

    private LocalDateTime created_at;

    private LocalDateTime updated_at;

    List<Item> itemList;

    static public Player newPlayer(String name){
        return Player.builder()
                .name(name)
                .id(null)
                .cash(BigDecimal.ZERO)
                .level(1)
                .created_at(LocalDateTime.now())
                .updated_at(LocalDateTime.now())
                .build();
    }

    public void replaceNullAttribute(Player player) {
        if(cash == null) cash = player.getCash();
        if(level == null) level = player.getLevel();
        if(name == null) name = player.getName();
        if(created_at == null) created_at = player.getCreated_at();
        if(updated_at == null) updated_at = player.getUpdated_at();

    }
    @JsonIgnore
    public LocalDateTime getCreatedAt(){
        return created_at;
    }

    public void setCreatedAt(LocalDateTime date){
        this.created_at = date;
    }

    @JsonIgnore
    public LocalDateTime getUpdatedAt(){
        return updated_at;
    }

    public void setUpdatedAt(LocalDateTime date){
        this.updated_at = date;
    }




}
