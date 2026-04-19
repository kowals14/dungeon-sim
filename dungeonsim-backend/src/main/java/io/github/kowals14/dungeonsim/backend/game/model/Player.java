package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.shared.enums.CharacterType;

import java.util.UUID;

public class Player {
    private final UUID playerId;
    private Character character;

    public Player() {
        playerId = UUID.randomUUID();
    }

    public Player(UUID playerId) {
        this.playerId = playerId;
    }

    public void createCharacter(String name) {
        character = new Character(name, CharacterType.PC);
    }

    public void createCharacter(String name, UUID uuid) {
        character = new Character(name, uuid, CharacterType.PC);
    }

    public UUID getPlayerId() {
        return playerId;
    }

    public Character getCharacter() {
        return character;
    }

    @Override
    public String toString() {
        return "Player (playerId: " + playerId + ") -> " + character.toString();
    }
}
