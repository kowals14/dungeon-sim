package io.github.kowals14.dungeonsim.backend.game.entity;

import io.github.kowals14.dungeonsim.backend.game.model.StatBlock;
import io.github.kowals14.dungeonsim.shared.enums.CharacterStatus;
import io.github.kowals14.dungeonsim.shared.enums.CharacterType;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "character_type")
@Table(name="character")
public class CharacterEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "character_id")
    private UUID uuid;

    private String name;

    @Embedded
    private StatBlock statBlock;

    @Enumerated(EnumType.STRING)
    private CharacterType type;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "weapon_name", referencedColumnName = "weapon_name")
    private WeaponEntity weapon;

    @Enumerated(EnumType.STRING)
    private CharacterStatus status;

    public CharacterEntity() {}

    public CharacterEntity(
            UUID uuid,
            String name,
            StatBlock statBlock,
            CharacterType type,
            WeaponEntity weapon,
            CharacterStatus status
    ) {
        this.uuid = uuid;
        this.name = name;
        this.statBlock = statBlock;
        this.type = type;
        this.weapon = weapon;
        this.status = status;
    }

    public CharacterEntity(
            String name,
            StatBlock statBlock,
            CharacterType type,
            WeaponEntity weapon,
            CharacterStatus status
    ) {
        this.name = name;
        this.statBlock = statBlock;
        this.type = type;
        this.weapon = weapon;
        this.status = status;
    }

    public UUID getUuid() {
        return uuid;
    }

    public String getName() {
        return name;
    }

    public CharacterType getType() {
        return type;
    }

    public WeaponEntity getWeapon() {
        return weapon;
    }

    public void setWeapon(WeaponEntity weapon) {
        this.weapon = weapon;
    }

    public CharacterStatus getStatus() {
        return status;
    }

    public void setStatus(CharacterStatus status) {
        this.status = status;
    }

    public StatBlock getStatBlock() {
        return statBlock;
    }

    public void setStatBlock(StatBlock statBlock) {
        this.statBlock = statBlock;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(CharacterType type) {
        this.type = type;
    }
}

