package com.zzorg.apps.repository;
import com.zzorg.apps.db.DatabaseConnection;
import com.zzorg.apps.entity.Player;
import com.zzorg.apps.exception.BusinessException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


public class PlayerDAO extends GeneralDAO<Player> implements PlayerRepository{

    private static final Logger logger = LoggerFactory.getLogger(PlayerDAO.class);

    private final String PLAYER_TABLE = "player";

    private final Connection db = DatabaseConnection.getConnection();

    public PlayerDAO(Connection connection,String table){
        super(connection,table,Player.class, null );
    }


    @Override
    public Player save(Player player){
        Player newPlayer = Player.newPlayer(player.getName());
        super.insert(newPlayer);
        return newPlayer;
    }

    @Override
    public Optional<Player> findById(Long id){
        Player playerFound  = super.findById(id);

        Optional<Player> optionalPlayer = Optional.ofNullable( super.findById(id));

        optionalPlayer.ifPresentOrElse(
                plyer -> logger.info("Player find by ID {} equal to {}", id, plyer),
                () -> logger.info("Player not found by ID: {} ", id) );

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
        return super.findAll();
    }
}
