package com.zzorg.apps.domain.repository.DAO;

import com.zzorg.apps.domain.entity.Item;
import com.zzorg.apps.domain.entity.Player;
import com.zzorg.apps.domain.exception.BusinessException;
import com.zzorg.apps.infrastructure.exception.DatabaseException;
import com.zzorg.apps.infrastructure.mapper.EntityMapper;
import com.zzorg.apps.domain.repository.ItemRepository;
import com.zzorg.apps.domain.repository.PlayerRepository;
import com.zzorg.apps.context.RepositoryFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;


public class ItemDAO extends GeneralDAO<Item> implements ItemRepository {

    private final RepositoryFactory repositoryFactory;


    public ItemDAO(RepositoryFactory repositoryFactory, Connection conn, String table){
        super(conn,table, Item.class,null);

        this.repositoryFactory = repositoryFactory;

    }


    @Override
    public Item save(Item entity) {
        PlayerRepository playerRepository = repositoryFactory.getPlayerRepository();

        entity.setId(super.insert(entity));
        Optional<Player> player = playerRepository.findById(entity.getPlayer_id());
        player.ifPresent(entity::setPlayer);
        return entity;
    }

    @Override
    public Optional<Item> findById(Long id) {
        return Optional.ofNullable(super.findById(id));
    }

    @Override
    public Optional<Item> update(Item entity) {
        Long id = entity.getId();
        if(id == null) throw new RuntimeException("Instance without ID settled");

        super.updateById(id, entity);

        return Optional.ofNullable(super.findById(id));
    }

    @Override
    public void deleteById(long id) {
        Item itemFound = super.findById(id);
        if(itemFound == null) throw  new BusinessException("There is no Item with ID: " + id);
        super.deleteById(id);
    }

    @Override
    public List<Item> findAll() {
        return super.findAll();
    }

    @Override
    public List<Item> findItemsByPlayerId(Long id) {
        String sql = String.format("SELECT * FROM %s WHERE player_id = ?",table);
        List<Item> items = new LinkedList<>();

        try (PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setLong(1,id);
            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    Item item = EntityMapper.mapResultSetToEntity(rs, Item.class);
                    items.add(item);
                }
            }

            return items;

        } catch (SQLException e) {
            throw new DatabaseException(e);
        }
    }
}
