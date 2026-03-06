package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.backend.game.enums.TileSurface;
import io.github.kowals14.dungeonsim.backend.game.enums.TileType;

import java.util.List;
import java.util.UUID;

public class Room {
    private final UUID roomId;
    private Tile[][] tiles;
    private List<Room> connectedRooms;

    public Room() {
        roomId = UUID.randomUUID();
        tiles = new Tile[][] {
                { new Tile(TileType.EMPTY, TileSurface.NORMAL), new Tile(TileType.EMPTY, TileSurface.NORMAL), new Tile(TileType.EMPTY, TileSurface.NORMAL)},
                { new Tile(TileType.OBSTACLE, TileSurface.NORMAL), new Tile(TileType.OBSTACLE, TileSurface.NORMAL), new Tile(TileType.EMPTY, TileSurface.NORMAL)},
                { new Tile(TileType.EMPTY, TileSurface.NORMAL), new Tile(TileType.EMPTY, TileSurface.NORMAL), new Tile(TileType.EMPTY, TileSurface.NORMAL)}
        };
    }

    public UUID getRoomId() {
        return roomId;
    }

    public Tile[][] getTiles() {
        return tiles;
    }

    public List<Room> getConnectedRooms() {
        return connectedRooms;
    }
}
