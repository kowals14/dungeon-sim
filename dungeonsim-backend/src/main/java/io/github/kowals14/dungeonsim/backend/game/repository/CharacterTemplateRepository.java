package io.github.kowals14.dungeonsim.backend.game.repository;

import io.github.kowals14.dungeonsim.backend.game.entity.CharacterTemplate;
import io.github.kowals14.dungeonsim.backend.game.enums.CharacterTier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CharacterTemplateRepository extends JpaRepository<CharacterTemplate, UUID> {
    List<CharacterTemplate> findByTier(CharacterTier tier);
}
