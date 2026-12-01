package io.github.kowals14.dungeonsim.backend.game.entity;

import io.github.kowals14.dungeonsim.backend.game.enums.RoomTier;
import io.github.kowals14.dungeonsim.backend.game.model.RoomPopulation;
import io.github.kowals14.dungeonsim.backend.game.model.Tile;
import io.github.kowals14.dungeonsim.backend.game.utility.Vector2D;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table (name = "room")
public class Room {
    @Id
    @GeneratedValue (strategy = GenerationType.UUID)
    @Column (name = "room_id")
    private UUID uuid;
    @Enumerated (EnumType.STRING)
    private RoomTier roomTier;
    @Transient
    private RoomPopulation roomPopulation = new RoomPopulation();
    private int width;
    private int height;
    @ElementCollection (fetch = FetchType.EAGER)
    @CollectionTable (name = "room_tile", joinColumns = @JoinColumn (name = "room_id"))
    private List<Tile> tiles = new ArrayList<>();

    public Room() { }

    public UUID getUuid() { return uuid; }

    public int getWidth() { return width; }

    public void setWidth(int width) { this.width = width; }

    public int getHeight() { return height; }

    public void setHeight(int height) { this.height = height; }

    public RoomPopulation getRoomPopulation() { return roomPopulation; }

    public void setRoomPopulation(RoomPopulation roomPopulation) {
        this.roomPopulation = roomPopulation;
    }

    public RoomTier getRoomTier() { return roomTier; }

    public void setRoomTier(RoomTier roomTier) {
        this.roomTier = roomTier;
    }

    public List<Tile> getTiles() { return tiles; }

    public void setTiles(List<Tile> tiles) {
        this.tiles = tiles;
    }

    public Tile setTile(
            Vector2D<Integer> vector2D,
            Tile tile
    ) {
        return tiles.set(vector2D.getX() * height + vector2D.getY(), tile);
    }

    public Tile getTile(Vector2D<Integer> vector2D) {
        if(vector2D.getX() * height + vector2D.getY() < 0) {
            System.out.println("Boop");
        }
        return tiles.get(vector2D.getX() * height + vector2D.getY());
    }
}
