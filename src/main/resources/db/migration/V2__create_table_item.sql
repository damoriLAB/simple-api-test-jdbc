CREATE TABLE item (
    id serial PRIMARY KEY ,
    player_id INTEGER,
    name VARCHAR(100) NOT NULL,
    type VARCHAR(50) NOT NULL,
    damage INT DEFAULT 0,
    peso DECIMAL(6,2) DEFAULT 0,
    stackable BOOLEAN DEFAULT FALSE,
    CONSTRAINT fk_item_player FOREIGN KEY(player_id) REFERENCES player(id)
);
