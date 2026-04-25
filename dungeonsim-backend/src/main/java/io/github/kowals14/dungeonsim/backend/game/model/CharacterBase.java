package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.backend.game.enums.CharacterClass;
import io.github.kowals14.dungeonsim.backend.game.enums.Species;
import jakarta.persistence.Embeddable;

@Embeddable
public class CharacterBase {
    private Attributes attributes;
    private Species species;
    private CharacterClass characterClass;

    public CharacterBase(
            Attributes attributes,
            Species species,
            CharacterClass characterClass
    ) {
        this.attributes = attributes;
        this.species = species;
        this.characterClass = characterClass;
    }

    public CharacterBase() {}

    public Attributes getAttributes() { return attributes; }

    public Species getSpecies() { return species; }

    public CharacterClass getCharacterClass() { return characterClass; }
}
