package io.github.kowals14.dungeonsim.backend.game.seeder;

import io.github.kowals14.dungeonsim.backend.game.entity.WeaponEntity;
import io.github.kowals14.dungeonsim.backend.game.repository.CharacterRepository;
import io.github.kowals14.dungeonsim.backend.game.repository.WeaponRepository;
import io.github.kowals14.dungeonsim.shared.enums.WeaponType;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeeder implements ApplicationRunner {
    private final WeaponRepository weaponRepository;
    private final CharacterRepository characterRepository;

    public DataSeeder(WeaponRepository weaponRepository, CharacterRepository characterRepository) {
        this.weaponRepository = weaponRepository;
        this.characterRepository = characterRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (weaponRepository.count() == 0) {
            weaponRepository.saveAll(List.of(
                    new WeaponEntity("Dagger",       20, 4,  WeaponType.MELEE,  1),
                    new WeaponEntity("Shortsword",   20, 6,  WeaponType.MELEE,  1),
                    new WeaponEntity("Longsword",    20, 8,  WeaponType.MELEE,  1),
                    new WeaponEntity("Greatsword",   20, 12, WeaponType.MELEE,  1),
                    new WeaponEntity("Handaxe",      20, 6,  WeaponType.MELEE,  1),
                    new WeaponEntity("Battleaxe",    20, 8,  WeaponType.MELEE,  1),
                    new WeaponEntity("Warhammer",    20, 8,  WeaponType.MELEE,  1),
                    new WeaponEntity("Spear",        20, 6,  WeaponType.MELEE,  2),
                    new WeaponEntity("Shortbow",     20, 6,  WeaponType.RANGED, 4),
                    new WeaponEntity("Longbow",      20, 8,  WeaponType.RANGED, 6),
                    new WeaponEntity("Crossbow",     20, 10, WeaponType.RANGED, 5),
                    new WeaponEntity("Staff",        20, 6,  WeaponType.MAGIC,  3),
                    new WeaponEntity("Wand",         20, 8,  WeaponType.MAGIC,  4),
                    new WeaponEntity("Tome",         20, 10, WeaponType.MAGIC,  3)
            ));
        }
        // TODO: Seed monster NPC's
    }
}
