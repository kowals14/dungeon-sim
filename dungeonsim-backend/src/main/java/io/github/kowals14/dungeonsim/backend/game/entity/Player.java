package io.github.kowals14.dungeonsim.backend.game.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table (name = "player")
public class Player {
    @Id
    private Integer id;

    @OneToOne (cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn (name = "character_id", referencedColumnName = "character_id")
    private PlayerCharacter character;


    public Player(
            PlayerCharacter character
    ) {
        this.character = character;
    }

    public Player() {
    }

    public Integer getId() { return id; }

    public PlayerCharacter getCharacter() { return character; }

    public void setCharacter(PlayerCharacter character) {
        this.character = character;
    }

    @Override
    public String toString() {
        return "Player (playerId: " + id + ") -> " + character.toString();
    }
}
