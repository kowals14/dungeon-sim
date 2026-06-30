package io.github.kowals14.dungeonsim.backend.game.entity;

import io.github.kowals14.dungeonsim.backend.game.enums.DungeonTier;
import io.github.kowals14.dungeonsim.backend.game.enums.RoomTier;
import jakarta.persistence.*;

import java.util.List;
import java.util.UUID;

@Entity
@Table (name = "dungeon")
public class Dungeon {
    @Id
    @GeneratedValue (strategy = GenerationType.UUID)
    @Column (name = "dungeon_id")
    private UUID uuid;

    @Enumerated (EnumType.STRING)
    private DungeonTier tier;

    @ElementCollection
    @CollectionTable (name = "dungeon_room_tiers", joinColumns = @JoinColumn (name = "dungeon_id"))
    @Column (name = "room_tier")
    @OrderColumn (name = "tier_index")
    @Enumerated (EnumType.STRING)
    private List<RoomTier> roomTiers;

    private int roomIndex;
    @OneToOne (fetch = FetchType.EAGER )
    @JoinColumn (name = "owner_player_id")
    private Player player;
    @OneToOne (cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER )
    @JoinColumn (name = "current_room_id")
    private Room room;
    @OneToOne (cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER )
    @JoinColumn (name = "round_id")
    private Round round;



    public Dungeon(
            DungeonTier tier,
            List<RoomTier> roomTiers,
            Player player,
            Room room,
            Round round
    ) {
        this.tier = tier;
        this.roomTiers = roomTiers;
        this.player = player;
        this.room = room;
        this.round = round;
        this.roomIndex = 0;
    }

    public Dungeon() { }

    public int getRoomIndex() { return roomIndex; }

    public void setRoomIndex(int roomIndex) { this.roomIndex = roomIndex; }

    public Player getPlayer() { return player; }

    public DungeonTier getTier() { return tier; }

    public Room getRoom() { return room; }

    public void setRoom(Room room) { this.room = room; }

    public Round getRound() { return round; }

    public void setRound(Round round) { this.round = round; }

    public UUID getUuid() { return uuid; }

    public List<RoomTier> getRoomTiers() { return roomTiers; }

    @Override
    public String toString() {
        return "Dungeon (dungeonId: " + uuid + ")";
    }
}
