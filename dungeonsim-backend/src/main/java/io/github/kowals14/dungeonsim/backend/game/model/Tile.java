package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.backend.game.enums.TileSurface;
import io.github.kowals14.dungeonsim.backend.game.enums.TileType;

public class Tile {
    private Character character;
    private TileSurface surface;
    private TileType type;

    public Tile(TileType type, TileSurface surface) {
        this.type = type;
        this.surface = surface;
        this.character = null;
    }

    public Character getCharacter() {
        return character;
    }

    /**
     * Sets the character that is standing on the tile and sets the tile's type as TileType.CHARACTER,
     * if character is null tile will be set as TileType.EMPTY
     * @param character
     */
    public void setCharacter(Character character) {
        if(character == null) {
            type = TileType.EMPTY;
        }
        else {
            this.character = character;
            type = TileType.CHARACTER;
        }
    }

    public void setType(TileType type) {
        this.type = type;
    }

    public TileSurface getSurface() {
        return surface;
    }

    public TileType getType() {
        return type;
    }
}
