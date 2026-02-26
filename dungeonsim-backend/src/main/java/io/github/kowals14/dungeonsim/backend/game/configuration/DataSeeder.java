package io.github.kowals14.dungeonsim.backend.game.configuration;

import io.github.kowals14.dungeonsim.backend.game.entity.TestEntity;
import io.github.kowals14.dungeonsim.backend.game.repository.TestRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner seedItems(TestRepository testRepository) {
        return args -> {
            if (testRepository.count() > 0) return;
            testRepository.save(new TestEntity("This is working correctly!"));
        };
    }
}
