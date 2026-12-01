package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.backend.game.enums.TileSurface;
import io.github.kowals14.dungeonsim.backend.game.enums.TileType;
import jakarta.persistence.Embeddable;

import java.util.UUID;

@Embeddable
public class Tile {
    private TileSurface surface;
    private UUID actorId;
    private TileType type;
    private int x;
    private int y;

    public Tile(
            TileType type,
            TileSurface surface,
            int x,
            int y
    ) {
        this.type = type;
        this.surface = surface;
        this.actorId = null;
        this.x = x;
        this.y = y;
    }

    public Tile() { }

    public int getX() { return x; }

    public void setX(int x) { this.x = x; }

    public int getY() { return y; }

    public void setY(int y) { this.y = y; }

    public UUID getActorId() {
        return actorId;
    }

    public void setCharacter(UUID characterId) {
        if (characterId == null) {
            this.actorId = null;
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
