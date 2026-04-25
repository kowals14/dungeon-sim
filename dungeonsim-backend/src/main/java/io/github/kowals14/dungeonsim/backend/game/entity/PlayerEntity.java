package io.github.kowals14.dungeonsim.backend.game.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "player")
public class PlayerEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "character_id", referencedColumnName = "character_id")
    private PlayerCharacterInstanceEntity characterEntity;

    public PlayerEntity() { }

    public PlayerEntity(PlayerCharacterInstanceEntity characterEntity) {
        this.characterEntity = characterEntity;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public PlayerCharacterInstanceEntity getCharacterEntity() {
        return characterEntity;
    }

    public void setCharacterEntity(PlayerCharacterInstanceEntity characterEntity) {
        this.characterEntity = characterEntity;
    }
}
