package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.backend.game.enums.TileSurface;
import io.github.kowals14.dungeonsim.backend.game.enums.TileType;

import java.util.*;

public class Room {
    private final UUID roomId;
    private Tile[][] tiles;
    private List<Room> connectedRooms;
    private Map<UUID, Character> characters;
    private Map<UUID, int[]> characterPositions;

    public Room() {
        roomId              = UUID.randomUUID();
        connectedRooms      = new ArrayList<Room>();
        characters          = new HashMap<UUID, Character>();
        characterPositions  = new HashMap<UUID, int[]>();
        tiles = new Tile[][] {
                {
                    new Tile(TileType.EMPTY, TileSurface.NORMAL),
                        new Tile(TileType.EMPTY, TileSurface.NORMAL),
                        new Tile(TileType.EMPTY, TileSurface.NORMAL)
                },
                {
                    new Tile(TileType.OBSTACLE, TileSurface.NORMAL),
                        new Tile(TileType.OBSTACLE, TileSurface.NORMAL),
                        new Tile(TileType.EMPTY, TileSurface.NORMAL)
                },
                {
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

    public List<Room> getConnectedRooms() {
        return connectedRooms;
    }

    public Character getCharacter(UUID id) {
        return characters.get(id);
    }

    public int getCharacterCount() { return characters.size(); }

    public int[] getCharacterPosition(UUID id) { return characterPositions.get(id); }

    public void setCharacterPosition(UUID id, int[] position) {
        if(position.length == 2) characterPositions.put(id, position);
    }

    public void addCharacter(Character character) { characters.put(character.getCharacterId(), character); }
}
