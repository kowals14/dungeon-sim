package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.shared.enums.TileSurface;
import io.github.kowals14.dungeonsim.shared.enums.TileType;

import java.util.UUID;

public class Tile {
    private UUID characterId;
    private TileSurface surface;
    private TileType type;

    public Tile(TileType type, TileSurface surface) {
        this.type = type;
        this.surface = surface;
        this.characterId = null;
    }

    public UUID getCharacterId() {
        return characterId;
    }

    public void setCharacter(UUID characterId) {
        if(characterId == null) {
            type = TileType.EMPTY;
        }
        else {
            this.characterId = characterId;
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
