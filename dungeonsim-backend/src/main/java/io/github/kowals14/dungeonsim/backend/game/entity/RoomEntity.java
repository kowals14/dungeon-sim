package io.github.kowals14.dungeonsim.backend.game.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "room")
public class RoomEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;
}
