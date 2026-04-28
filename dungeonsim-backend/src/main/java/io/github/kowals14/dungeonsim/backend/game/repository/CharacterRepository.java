package io.github.kowals14.dungeonsim.backend.game.repository;

import io.github.kowals14.dungeonsim.backend.game.entity.Character;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CharacterRepository extends JpaRepository<Character, UUID> {
}
