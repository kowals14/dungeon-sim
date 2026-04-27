package io.github.kowals14.dungeonsim.backend.game.repository;

import io.github.kowals14.dungeonsim.backend.game.entity.CharacterTemplateEntity;
import io.github.kowals14.dungeonsim.backend.game.enums.CharacterDifficulty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CharacterTemplateRepository extends JpaRepository<CharacterTemplateEntity, UUID> {
    List<CharacterTemplateEntity> findByDifficulty(CharacterDifficulty difficulty);
}
