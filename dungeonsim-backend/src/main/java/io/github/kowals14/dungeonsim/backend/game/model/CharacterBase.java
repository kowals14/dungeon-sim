package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.backend.game.enums.CharacterClass;
import io.github.kowals14.dungeonsim.backend.game.enums.Species;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Embeddable
public class CharacterBase {
    private final Attributes attributes;

    @Enumerated (EnumType.STRING)
    private final Species species;

    @Enumerated (EnumType.STRING)
    private final CharacterClass characterClass;

    public CharacterBase(
            Attributes attributes,
            Species species,
            CharacterClass characterClass
    ) {
        this.attributes = attributes;
        this.species = species;
        this.characterClass = characterClass;
    }

    public CharacterBase() {
        this.attributes = new Attributes();
        this.species = Species.NONE;
        this.characterClass = CharacterClass.NONE;
    }

    public Attributes getAttributes() { return attributes; }

    public Species getSpecies() { return species; }

    public CharacterClass getCharacterClass() { return characterClass; }
}
