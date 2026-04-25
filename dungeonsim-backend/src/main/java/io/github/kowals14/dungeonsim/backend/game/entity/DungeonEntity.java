package io.github.kowals14.dungeonsim.backend.game.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "dungeon")
public class DungeonEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;
}
