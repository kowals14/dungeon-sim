package io.github.kowals14.dungeonsim.backend.game.repository;

import io.github.kowals14.dungeonsim.backend.game.entity.Dungeon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface DungeonRepository extends JpaRepository<Dungeon, UUID> {
    Optional<Dungeon> findByPlayer_Uuid (UUID uuid);
}