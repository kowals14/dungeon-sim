package io.github.kowals14.dungeonsim.backend.game.repository;

import io.github.kowals14.dungeonsim.backend.game.entity.PlayerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PlayerRepository extends JpaRepository<PlayerEntity, UUID> { }
