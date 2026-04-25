package io.github.kowals14.dungeonsim.backend.game.entity;

import io.github.kowals14.dungeonsim.backend.game.model.CharacterBase;
import io.github.kowals14.dungeonsim.shared.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.shared.enums.CharacterType;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Inheritance (strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn (name = "character_type")
@Table (name = "character")
public abstract class CharacterInstanceEntity {
    @Id
    @GeneratedValue (strategy = GenerationType.UUID)
    @Column (name = "character_id")
    private UUID uuid;

    private String name;

    @Embedded
    private CharacterBase characterBase;

    @ManyToOne (fetch = FetchType.EAGER)
    @JoinColumn (name = "weapon_name", referencedColumnName = "weapon_name")
    private WeaponEntity weaponEntity;

    @Enumerated (EnumType.STRING)
    private CharacterStatus status;

    public CharacterInstanceEntity() { }

    public CharacterInstanceEntity(
            String name,
            CharacterBase characterBase,
            WeaponEntity weaponEntity,
            CharacterStatus status
    ) {
        this.name = name;
        this.characterBase = characterBase;
        this.weaponEntity = weaponEntity;
        this.status = status;
    }

    public UUID getUuid() { return uuid; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public CharacterBase getCharacterBase() { return characterBase; }

    public void setCharacterBase(CharacterBase characterBase) {
        this.characterBase = characterBase;
    }

    public WeaponEntity getWeaponEntity() { return weaponEntity; }

    public void setWeaponEntity(WeaponEntity weaponEntity) { this.weaponEntity = weaponEntity; }

    public CharacterStatus getStatus() { return status; }

    public void setStatus(CharacterStatus status) { this.status = status; }

    public abstract CharacterType getType();
}

