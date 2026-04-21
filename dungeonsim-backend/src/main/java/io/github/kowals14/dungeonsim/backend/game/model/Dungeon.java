package io.github.kowals14.dungeonsim.backend.game.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Dungeon {
    private final UUID uuid;
    private List<Player> players;
    private List<Room> rooms;
    private Room currentRoom;

    public Dungeon() {
        uuid = UUID.randomUUID();
        players     = new ArrayList<Player>();
        rooms       = new ArrayList<Room>();
        rooms.add(new Room());
        currentRoom = rooms.get(0);
    }

    public Dungeon(UUID uuid) {
        this.uuid = uuid;
        players     = new ArrayList<Player>();
        rooms       = new ArrayList<Room>();
        rooms.add(new Room());
        currentRoom = rooms.get(0);
    }

    public void addPlayer(Player player) {
        if(!players.contains(player)) {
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
        return "Dungeon (dungeonId: " + uuid + ") Players: " + players.size() + " Rooms: " + rooms.size();
    }
}
