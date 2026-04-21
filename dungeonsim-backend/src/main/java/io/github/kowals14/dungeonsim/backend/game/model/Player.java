package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.shared.enums.CharacterType;

import java.util.UUID;

public class Player {
    private final UUID uuid;
    private Character character;

    public Player(UUID uuid, Character character) {
        this.uuid = uuid;
        this.character = character;
    }

    public void createCharacter(String name, UUID uuid) {
        character = new Character(name, uuid, CharacterType.PC);
    }

    public UUID getUuid() {
        return uuid;
    }

    public Character getCharacter() {
        return character;
    }

    @Override
    public String toString() {
        return "Player (playerId: " + uuid + ") -> " + character.toString();
    }
}
