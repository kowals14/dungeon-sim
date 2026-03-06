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

    public TileSurface getSurface() {
        return surface;
    }

    public TileType getType() {
        return type;
    }
}
