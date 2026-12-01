package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.backend.game.entity.Character;
import io.github.kowals14.dungeonsim.backend.game.enums.CharacterType;
import io.github.kowals14.dungeonsim.backend.game.utility.Vector2D;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class RoomPopulation {
    private final Map<UUID, io.github.kowals14.dungeonsim.backend.game.entity.Character> characters;
    private final Map<UUID, Vector2D<Integer>> characterPositions;
    private int npcCount;
    private int playerCount;

    public RoomPopulation() {
        this.characters = new HashMap<>();
        this.characterPositions = new HashMap<>();
        this.npcCount = 0;
        this.playerCount = 0;
    }

    public void addCharacter(
            io.github.kowals14.dungeonsim.backend.game.entity.Character character,
            Vector2D<Integer> position
    ) {
        characters.put(character.getUuid(), character);
        characterPositions.put(character.getUuid(), position);
        if (character.getType() == CharacterType.NPC) npcCount++;
        else playerCount++;
    }

    public void removeCharacter(UUID uuid) {
        io.github.kowals14.dungeonsim.backend.game.entity.Character
                character = characters.remove(uuid);
        characterPositions.remove(uuid);
        if (character.getType() == CharacterType.NPC) npcCount--;
        else playerCount--;
    }

    public io.github.kowals14.dungeonsim.backend.game.entity.Character getCharacter(UUID uuid) {
        return characters.get(uuid);
    }

    public Vector2D<Integer> getPosition(UUID uuid) { return characterPositions.get(uuid); }

    public void setPosition(
            UUID uuid,
            Vector2D<Integer> position
    ) { characterPositions.put(uuid, position); }

    public Map<UUID, Character> getCharacters() { return characters; }

    public Map<UUID, Vector2D<Integer>> getCharacterPositions() { return characterPositions; }

    public int getNpcCount() { return npcCount; }

    public void setNpcCount(int npcCount) { this.npcCount = npcCount; }

    public int getPlayerCount() { return playerCount; }

    public void setPlayerCount(int playerCount) { this.playerCount = playerCount; }
}