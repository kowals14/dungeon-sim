package io.github.kowals14.dungeonsim.backend.game.entity;

import io.github.kowals14.dungeonsim.backend.game.enums.RoomTier;
import io.github.kowals14.dungeonsim.backend.game.model.Tile;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table (name = "room")
public class RoomEntity {
    @Id
    @GeneratedValue (strategy = GenerationType.UUID)
    @Column (name = "room_id")
    private UUID roomId;

    @Enumerated (EnumType.STRING)
    private RoomTier roomTier;

    private int width;
    private int height;

    @ElementCollection (fetch = FetchType.EAGER)
    @CollectionTable (name = "room_tile", joinColumns = @JoinColumn (name = "room_id"))
    private List<Tile> tiles = new ArrayList<>();

    public RoomEntity() { }

    public RoomEntity(
            RoomTier roomTier,
            int width,
            int height
    ) {
        this.roomTier = roomTier;
        this.width = width;
        this.height = height;
    }

    public UUID getRoomId() { return roomId; }

    public RoomTier getRoomTier() { return roomTier; }

    public int getWidth() { return width; }

    public int getHeight() { return height; }

    public List<Tile> getTiles() { return tiles; }

    public void setTiles(List<Tile> tiles) { this.tiles = tiles; }
}
