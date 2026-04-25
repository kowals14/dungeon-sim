package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.backend.game.enums.RoomTier;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Dungeon {
    private final UUID uuid;
    private final List<Player> players;
    private final List<Room> rooms;
    private final Room currentRoom;

    public Dungeon(UUID uuid) {
        this.uuid = uuid;
        players = new ArrayList<Player>();
        rooms = new ArrayList<Room>();
        rooms.add(new Room(RoomTier.EASY));
        currentRoom = rooms.get(0);
    }

    public void addPlayer(Player player) {
        if (!players.contains(player)) {
            players.add(player);
        }
    }

    public UUID getUuid() {
        return uuid;
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }

    @Override
    public String toString() {
        return "Dungeon (dungeonId: " + uuid + ") Players: " + players.size() + " Rooms: " +
               rooms.size();
    }
}
