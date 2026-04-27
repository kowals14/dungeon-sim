package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.backend.game.enums.DungeonTier;
import io.github.kowals14.dungeonsim.backend.game.enums.RoomTier;

import java.util.List;
import java.util.UUID;

public class Dungeon {
    private final UUID uuid;
    private final DungeonTier tier;
    private final List<RoomTier> roomTiers;
    private final PlayerLobby lobby;
    private Room room;
    private Round round;

    public Dungeon(
            UUID uuid,
            DungeonTier tier,
            Player owner,
            List<RoomTier> roomTiers,
            Room room,
            Round round
    ) {
        this.uuid = uuid;
        this.tier = tier;
        this.roomTiers = roomTiers;
        //TODO: For now this is just going to be a single player lobby, later down the line might add multiplayer functionality
        this.lobby = new PlayerLobby(owner, 1);
        this.room = room;
        this.round = round;
    }

    public PlayerLobby getLobby() { return lobby; }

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
