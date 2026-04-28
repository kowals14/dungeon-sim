package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.backend.game.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PlayerLobby {
    private final Player owner;
    private final List<Player> connectedPlayers;
    private final int lobbyCap;

    PlayerLobby(
            Player owner,
            int lobbyCap
    ) {
        this.owner = owner;
        this.lobbyCap = lobbyCap;
        this.connectedPlayers = new ArrayList<Player>(lobbyCap);
    }

    public Player getOwner() { return owner; }

    public List<Player> getConnectedPlayers() { return connectedPlayers; }

    public List<Player> getLobby() {
        return Stream.concat(Stream.of(owner), connectedPlayers.stream())
                     .collect(Collectors.toList());
    }

    public void addPlayer(Player player) {
        if (connectedPlayers.size() < lobbyCap - 1) connectedPlayers.add(player);
    }

    public void removePlayer(Player player) {
        connectedPlayers.remove(player);
    }
}
