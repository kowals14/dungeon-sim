package io.github.kowals14.dungeonsim.backend.game.model;

import java.util.UUID;

public class Player {
    private final UUID uuid;
    private PlayerCharacter character;

    public Player(
            UUID uuid,
            PlayerCharacter character
    ) {
        this.uuid = uuid;
        this.character = character;
    }

    public UUID getUuid() { return uuid; }

    public PlayerCharacter getCharacter() { return character; }

    public void setCharacter(PlayerCharacter character) {
        this.character = character;
    }

    @Override
    public String toString() {
        return "Player (playerId: " + uuid + ") -> " + character.toString();
    }
}
