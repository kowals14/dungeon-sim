package io.github.kowals14.dungeonsim.backend.game.entity;

import io.github.kowals14.dungeonsim.backend.game.enums.DungeonTier;
import io.github.kowals14.dungeonsim.backend.game.enums.RoomTier;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table (name = "dungeon")
public class DungeonEntity {
    @Id
    @GeneratedValue (strategy = GenerationType.UUID)
    @Column (name = "dungeon_id")
    private UUID dungeonId;

    @Enumerated (EnumType.STRING)
    private DungeonTier tier;

    @ElementCollection
    @CollectionTable (name = "dungeon_room_tiers", joinColumns = @JoinColumn (name = "dungeon_id"))
    @Column (name = "room_tier")
    @OrderColumn (name = "tier_index")
    @Enumerated (EnumType.STRING)
    private List<RoomTier> roomTiers = new ArrayList<>();

    private int currentRoomIndex;

    private boolean active;

    @OneToOne (fetch = FetchType.LAZY)
    @JoinColumn (name = "owner_player_id")
    private PlayerEntity owner;

    @OneToOne (cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JoinColumn (name = "current_room_id")
    private RoomEntity currentRoom;
    @OneToOne (cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JoinColumn (name = "round_id")
    private RoundEntity round;

    public DungeonEntity() { }

    public DungeonEntity(
            DungeonTier tier,
            PlayerEntity owner,
            List<RoomTier> roomTiers,
            RoomEntity currentRoom,
            RoundEntity round
    ) {
        this.tier = tier;
        this.owner = owner;
        this.roomTiers = roomTiers;
        this.currentRoomIndex = 0;
        this.active = true;
        this.currentRoom = currentRoom;
        this.round = round;
    }

    public RoundEntity getRound() { return round; }

    public void setRound(RoundEntity round) {
        this.round = round;
    }

    public UUID getDungeonId() { return dungeonId; }

    public DungeonTier getTier() { return tier; }

    public List<RoomTier> getRoomTiers() { return roomTiers; }

    public int getCurrentRoomIndex() { return currentRoomIndex; }

    public void setCurrentRoomIndex(int currentRoomIndex) {
        this.currentRoomIndex = currentRoomIndex;
    }

    public boolean isActive() { return active; }

    public void setActive(boolean active) { this.active = active; }

    public PlayerEntity getOwner() { return owner; }

    public RoomEntity getCurrentRoom() { return currentRoom; }

    public void setCurrentRoom(RoomEntity currentRoom) { this.currentRoom = currentRoom; }
}
