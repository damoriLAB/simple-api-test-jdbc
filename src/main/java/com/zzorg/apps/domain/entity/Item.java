package com.zzorg.apps.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.zzorg.apps.domain.annotation.PrimaryKey;
import lombok.*;

import java.math.BigDecimal;


@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@ToString(exclude = {"player"})
@Setter
public class Item {

    @PrimaryKey
    private Long id;
    private String name;

    private Long player_id;

    private String type;

    private Integer damage;
    private BigDecimal peso;

    @JsonIgnore
    private Player player;

    private Boolean stackable;



    public void replaceNullAttribute(Item item) {
        if(name == null) name = item.getName();
        if(type == null) type = item.getType();
        if(damage == null) damage = item.getDamage();
        if(peso == null) peso = item.getPeso();
        if(stackable == null) stackable = item.getStackable();
    }

    static public Item createNew(String name, String type, Integer damage, BigDecimal peso, Boolean stackable, Long player_id) {
        return Item.builder()
                .name(name)
                .type(type)
                .damage(damage)
                .peso(peso)
                .player_id(player_id)
                .stackable(stackable)
                .build();
    }
}
