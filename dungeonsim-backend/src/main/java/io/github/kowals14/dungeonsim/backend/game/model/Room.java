package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.shared.enums.TileSurface;
import io.github.kowals14.dungeonsim.shared.enums.TileType;
import io.github.kowals14.dungeonsim.shared.utility.Matrix;
import io.github.kowals14.dungeonsim.shared.utility.Vector2D;

import java.util.*;



public class Room {
    private final UUID roomId;
    private Matrix<Tile> tiles;
    private List<Room> connectedRooms;
    private Map<UUID, Character> characters;
    private Map<UUID, Vector2D> characterPositions;
    private int npcCount;
    private int playerCount;
    private Round round;

    private final Tile[][] testTileMap = {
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
                new Tile(TileType.EMPTY, TileSurface.NORMAL)
        },
        {
                new Tile(TileType.EMPTY, TileSurface.NORMAL),
                new Tile(TileType.EMPTY, TileSurface.NORMAL),
                new Tile(TileType.EMPTY, TileSurface.NORMAL),
                new Tile(TileType.EMPTY, TileSurface.NORMAL)
        }
    };

    public Room() {
        roomId              = UUID.randomUUID();
        connectedRooms      = new ArrayList<Room>();
        characters          = new HashMap<UUID, Character>();
        characterPositions  = new HashMap<UUID, Vector2D>();
        npcCount = 0;
        playerCount = 0;
        tiles = new Matrix<Tile>(4, 4, testTileMap );
        round = new Round();
    }

    public UUID getRoomId() {
        return roomId;
    }

    public Matrix<Tile> getTiles() { return tiles; }

    public Tile getTile(int x, int y) {
        return tiles.get(x, y);
    }

    public Tile getTile(Vector2D vector2D) { return tiles.get(vector2D.getX(),vector2D.getY()); }

    public List<Room> getConnectedRooms() {
        return connectedRooms;
    }

    public Character getCharacter(UUID id) {
        return characters.get(id);
    }

    public Character getCharacter(int x, int y) {
        return tiles.get(x, y)
                .getType()
                .equals(TileType.CHARACTER) ? characters.get(tiles.get(x, y).getCharacterId()) : null; }

    public Character getCharacter(Vector2D characterPosition) {
        return getCharacter(characterPosition.getX(), characterPosition.getY()); }

    public Map<UUID, Character> getCharacters() { return characters; }

    public int getCharacterCount() { return characters.size(); }

    public Vector2D getCharacterPosition(UUID id) { return characterPositions.get(id); }

    public Vector2D getCharacterPosition(Character character) {
        return characterPositions.get(character.getCharacterId()); }

    public Round getRound() {
        return round;
    }

    public void setRound(Round round) { this.round = new Round(round); }

    public void setCharacterPosition(UUID id, Vector2D position) { characterPositions.put(id, position); }

    public void setCharacterPosition(Character character, Vector2D position) {
        characterPositions.put(character.getCharacterId(), position); }

    public void addCharacter(Character character) { characters.put(character.getCharacterId(), character); }

    public Map<UUID, Vector2D> getCharacterPositions() {
        return characterPositions;
    }

    public int getNpcCount() {
        return npcCount;
    }

    public void setNpcCount(int npcCount) {
        this.npcCount = npcCount;
    }

    public int getPlayerCount() {
        return playerCount;
    }

    public void setPlayerCount(int playerCount) {
        this.playerCount = playerCount;
    }
}
