package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.backend.game.enums.RoomTier;
import io.github.kowals14.dungeonsim.shared.utility.Matrix;
import io.github.kowals14.dungeonsim.shared.utility.Vector2D;

import java.util.UUID;


public class Room {
    private final RoomTier roomTier;
    private final Matrix<Tile> tiles;
    private RoomPopulation roomPopulation;

    public Room(
            RoomTier roomTier,
            Matrix<Tile> tiles
    ) {
        this.roomTier = roomTier;
        this.tiles = tiles;
    }

    public RoomPopulation getRoomPopulation() { return roomPopulation; }

    public void setRoomPopulation(RoomPopulation roomPopulation) {
        this.roomPopulation = roomPopulation;
    }

    public RoomTier getRoomTier() { return roomTier; }

    public Matrix<Tile> getTiles() { return tiles; }

    public Tile getTile(Vector2D<Integer> vector2D) {
        return tiles.get(vector2D.getX(), vector2D.getY());
    }
}
