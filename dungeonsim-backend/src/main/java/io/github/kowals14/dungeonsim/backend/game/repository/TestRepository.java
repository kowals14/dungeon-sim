package io.github.kowals14.dungeonsim.backend.game.repository;

import io.github.kowals14.dungeonsim.backend.game.entity.TestEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TestRepository extends JpaRepository<TestEntity, Long> { }
