package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.shared.enums.TileSurface;
import io.github.kowals14.dungeonsim.shared.enums.TileType;
import jakarta.persistence.Embeddable;

import java.util.UUID;

@Embeddable
public class Tile {
    private TileSurface surface;
    private UUID actorId;
    private TileType type;

    public Tile(
            TileType type,
            TileSurface surface
    ) {
        this.type = type;
        this.surface = surface;
        this.actorId = null;
    }

    public Tile() { }

    public UUID getActorId() {
        return actorId;
    }

    public void setCharacter(UUID characterId) {
        if (characterId == null) {
            type = TileType.EMPTY;
        } else {
            this.actorId = characterId;
            type = TileType.CHARACTER;
        }
    }

    public TileSurface getSurface() {
        return surface;
    }

    public TileType getType() {
        return type;
    }

    public void setType(TileType type) {
        this.type = type;
    }
}
