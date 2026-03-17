package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.backend.game.enums.TileSurface;
import io.github.kowals14.dungeonsim.backend.game.enums.TileType;
import io.github.kowals14.dungeonsim.backend.game.utility.Vector2D;

import java.util.*;

public class Room {
    private final UUID roomId;
    private Tile[][] tiles;
    private List<Room> connectedRooms;
    private Map<UUID, Character> characters;
    private Map<UUID, Vector2D> characterPositions;

    public Room() {
        roomId              = UUID.randomUUID();
        connectedRooms      = new ArrayList<Room>();
        characters          = new HashMap<UUID, Character>();
        characterPositions  = new HashMap<UUID, Vector2D>();
        tiles = new Tile[][] {
                {
                        new Tile(TileType.EMPTY, TileSurface.NORMAL),
                        new Tile(TileType.EMPTY, TileSurface.NORMAL),
                        new Tile(TileType.EMPTY, TileSurface.NORMAL),
                        new Tile(TileType.EMPTY, TileSurface.NORMAL)
                },
                {
                        new Tile(TileType.EMPTY, TileSurface.NORMAL),
                        new Tile(TileType.EMPTY, TileSurface.NORMAL),
                        new Tile(TileType.EMPTY, TileSurface.NORMAL),
                        new Tile(TileType.EMPTY, TileSurface.NORMAL)
                },
                {
                    new Tile(TileType.EMPTY, TileSurface.NORMAL),
                    new Tile(TileType.OBSTACLE, TileSurface.NORMAL),
                    new Tile(TileType.OBSTACLE, TileSurface.NORMAL),
                    new Tile(TileType.OBSTACLE, TileSurface.NORMAL)
                },
                {
                    new Tile(TileType.EMPTY, TileSurface.NORMAL),
                    new Tile(TileType.EMPTY, TileSurface.NORMAL),
                    new Tile(TileType.EMPTY, TileSurface.NORMAL),
                    new Tile(TileType.EMPTY, TileSurface.NORMAL)
                }
        };
    }

    public UUID getRoomId() {
        return roomId;
    }

    public Tile[][] getTiles() {
        return tiles;
    }

    public Tile getTile(int x, int y) {
        return tiles[x][y];
    }

    public Tile getTile(Vector2D vector2D) {
        return tiles[vector2D.getX()][vector2D.getY()];
    }

    public List<Room> getConnectedRooms() {
        return connectedRooms;
    }

    public Character getCharacter(UUID id) {
        return characters.get(id);
    }

    public int getCharacterCount() { return characters.size(); }

    public Vector2D getCharacterPosition(UUID id) { return characterPositions.get(id); }

    public Vector2D getCharacterPosition(Character character) { return characterPositions.get(character.getCharacterId()); }

    public void setCharacterPosition(UUID id, Vector2D position) { characterPositions.put(id, position); }

    public void addCharacter(Character character) { characters.put(character.getCharacterId(), character); }
}
