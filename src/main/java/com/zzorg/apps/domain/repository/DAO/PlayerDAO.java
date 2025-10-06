package com.zzorg.apps.domain.repository.DAO;
import com.zzorg.apps.domain.entity.Item;
import com.zzorg.apps.domain.entity.Player;
import com.zzorg.apps.domain.exception.BusinessException;
import com.zzorg.apps.domain.repository.ItemRepository;
import com.zzorg.apps.domain.repository.PlayerRepository;
import com.zzorg.apps.context.RepositoryFactory;
import com.zzorg.apps.infrastructure.exception.DatabaseException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.*;


public class PlayerDAO extends GeneralDAO<Player> implements PlayerRepository {

    private static final Logger logger = LoggerFactory.getLogger(PlayerDAO.class);


    private final RepositoryFactory repositoryFactory;

    public PlayerDAO(RepositoryFactory repositoryFactory, Connection connection,String table){
        super(connection,table,Player.class, null );
        this.repositoryFactory = repositoryFactory;
    }


    @Override
    public Player save(Player player){
        Player newPlayer = Player.newPlayer(player.getName());
        super.insert(newPlayer);
        return newPlayer;
    }

    @Override
    public Optional<Player> findById(Long id){
        ItemRepository itemRepository = repositoryFactory.getItemRepository();

        Optional<Player> optionalPlayer = Optional.ofNullable( super.findById(id));

        if(optionalPlayer.isPresent()){
            Player player = optionalPlayer.get();
            List<Item> items = itemRepository.findItemsByPlayerId(player.getId());
            for (Item item : items){
                item.setPlayer(player);
            }
            player.setItemList(items);
        }

        return optionalPlayer;
    }

    @Override
    public Optional<Player> update(Player player) {
        Long id = player.getId();
        if(id == null) throw new RuntimeException("Instance without ID settled");
        player.setUpdatedAt(LocalDateTime.now());

        super.updateById(id,player);
        return Optional.ofNullable(super.findById(id));
    }

    @Override
    public void deleteById(long id) {
        Player foundedPlayer = super.findById(id);
        if(foundedPlayer == null) throw  new BusinessException("There is no Player with ID: " + id);

        super.deleteById(id);
    }

    @Override
    public List<Player> findAll() {

        String sql = "SELECT p.id AS player_id,p.cash AS player_cash, p.level AS player_level, p.name as player_name, created_at, updated_at, " +
                "i.id AS item_id, i.name AS item_name , i.stackable, i.peso , i.damage, i.type " +
                "FROM player p "
        + " LEFT JOIN item i ON i.player_id=p.id";

        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()){
            Map<Long,Player> map = new HashMap<>();

            while (rs.next()) {
                Long player_id = Integer.toUnsignedLong(rs.getInt("player_id"));

                Player player = map.computeIfAbsent(player_id, id -> {
                    try {
                        LocalDateTime createdAt = rs.getTimestamp("created_at").toLocalDateTime();
                        LocalDateTime updatedAt = rs.getTimestamp("updated_at").toLocalDateTime();

                        return Player.builder()
                                .id(id)
                                .cash(rs.getBigDecimal("player_cash"))
                                .level(rs.getInt("player_level"))
                                .name(rs.getString("player_name"))
                                .created_at(createdAt)
                                .updated_at(updatedAt)
                                .itemList(new LinkedList<>())
                                .build();
                    } catch (SQLException e) {
                        throw new DatabaseException(e);
                    }
                });


                Long item_id = Integer.toUnsignedLong(rs.getInt("item_id"));
                Item item = Item.builder()
                        .id(item_id)
                        .player(player)
                        .player_id(player_id)
                        .name("item_name")
                        .damage(rs.getInt("damage"))
                        .peso(rs.getBigDecimal("peso"))
                        .type(rs.getString("type"))
                        .stackable(rs.getBoolean("stackable"))
                        .build();

                player.getItemList().add(item);
            }

            return map.values().stream().toList();
        } catch (SQLException e) {
            throw new DatabaseException(e);
        }
    }
}
