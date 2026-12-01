package io.github.kowals14.dungeonsim.shared.dto;

import io.github.kowals14.dungeonsim.shared.enums.CharacterTier;
import io.github.kowals14.dungeonsim.shared.utility.Vector2D;

import java.util.Objects;
import java.util.UUID;

public record CharacterDTO(
        UUID characterId,
        String name,
        int health,
        CharacterTier tier,
        Vector2D<Integer> coordinates
) {

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof CharacterDTO that)) return false;
        return health == that.health && Objects.equals(name, that.name) &&
               Objects.equals(characterId, that.characterId) && tier == that.tier &&
               Objects.equals(coordinates, that.coordinates);
    }

    @Override
    public int hashCode() {
        return Objects.hash(characterId, name, health, tier, coordinates);
    }
}
