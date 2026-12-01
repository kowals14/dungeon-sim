package io.github.kowals14.dungeonsim.backend.auth.repository;

import io.github.kowals14.dungeonsim.backend.auth.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
}
