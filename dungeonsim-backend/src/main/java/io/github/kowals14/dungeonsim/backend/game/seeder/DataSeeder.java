package io.github.kowals14.dungeonsim.backend.game.seeder;

import io.github.kowals14.dungeonsim.backend.game.entity.CharacterTemplateEntity;
import io.github.kowals14.dungeonsim.backend.game.entity.WeaponEntity;
import io.github.kowals14.dungeonsim.backend.game.enums.CharacterClass;
import io.github.kowals14.dungeonsim.backend.game.enums.CharacterDifficulty;
import io.github.kowals14.dungeonsim.backend.game.enums.Species;
import io.github.kowals14.dungeonsim.backend.game.model.Attributes;
import io.github.kowals14.dungeonsim.backend.game.model.CharacterBase;
import io.github.kowals14.dungeonsim.backend.game.repository.CharacterTemplateRepository;
import io.github.kowals14.dungeonsim.backend.game.repository.WeaponRepository;
import io.github.kowals14.dungeonsim.shared.enums.WeaponType;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeeder implements ApplicationRunner {
    private final WeaponRepository weaponRepository;
    private final CharacterTemplateRepository characterTemplateRepository;

    public DataSeeder(
            WeaponRepository weaponRepository,
            CharacterTemplateRepository characterTemplateRepository
    ) {
        this.weaponRepository = weaponRepository;
        this.characterTemplateRepository = characterTemplateRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (weaponRepository.count() == 0) {
            weaponRepository.saveAll(List.of(
                    new WeaponEntity("Dagger", 20, 4, WeaponType.MELEE, 1),
                    new WeaponEntity("Shortsword", 20, 6, WeaponType.MELEE, 1),
                    new WeaponEntity("Longsword", 20, 8, WeaponType.MELEE, 1),
                    new WeaponEntity("Greatsword", 20, 12, WeaponType.MELEE, 1),
                    new WeaponEntity("Handaxe", 20, 6, WeaponType.MELEE, 1),
                    new WeaponEntity("Battleaxe", 20, 8, WeaponType.MELEE, 1),
                    new WeaponEntity("Warhammer", 20, 8, WeaponType.MELEE, 1),
                    new WeaponEntity("Spear", 20, 6, WeaponType.MELEE, 2),
                    new WeaponEntity("Shortbow", 20, 6, WeaponType.RANGED, 4),
                    new WeaponEntity("Longbow", 20, 8, WeaponType.RANGED, 6),
                    new WeaponEntity("Crossbow", 20, 10, WeaponType.RANGED, 5),
                    new WeaponEntity("Staff", 20, 6, WeaponType.MAGIC, 3),
                    new WeaponEntity("Wand", 20, 8, WeaponType.MAGIC, 4),
                    new WeaponEntity("Tome", 20, 10, WeaponType.MAGIC, 3),
                    new WeaponEntity("Claws", 20, 6, WeaponType.MELEE, 1),
                    new WeaponEntity("Bite", 20, 8, WeaponType.MELEE, 1),
                    new WeaponEntity("Tail Swipe", 20, 6, WeaponType.MELEE, 2),
                    new WeaponEntity("Fire Breath", 20, 10, WeaponType.MAGIC, 3),
                    new WeaponEntity("Frost Breath", 20, 8, WeaponType.MAGIC, 3),
                    new WeaponEntity("Poison Spit", 20, 6, WeaponType.RANGED, 4),
                    new WeaponEntity("Dark Magic", 20, 8, WeaponType.MAGIC, 4),
                    new WeaponEntity("Smash", 20, 10, WeaponType.MELEE, 1)
            ));
        }
        if (characterTemplateRepository.count() == 0) {
            characterTemplateRepository.saveAll(List.of(
                    new CharacterTemplateEntity(
                            "Goblin",
                            new CharacterBase(
                                    new Attributes(10, 2, 1, 3),
                                    Species.GOBLIN,
                                    CharacterClass.ROGUE
                            ),
                            weaponRepository.findById("Dagger")
                                            .orElseThrow(),
                            CharacterDifficulty.EASY
                    ), new CharacterTemplateEntity(
                            "Rat",
                            new CharacterBase(
                                    new Attributes(5, 1, 1, 4),
                                    Species.BEAST,
                                    CharacterClass.BEAST
                            ),
                            weaponRepository.findById("Bite")
                                            .orElseThrow(),
                            CharacterDifficulty.EASY
                    ), new CharacterTemplateEntity(
                            "Skeleton",
                            new CharacterBase(
                                    new Attributes(12, 2, 2, 2),
                                    Species.UNDEAD,
                                    CharacterClass.UNDEAD
                            ),
                            weaponRepository.findById("Shortsword")
                                            .orElseThrow(),
                            CharacterDifficulty.EASY
                    ), new CharacterTemplateEntity(
                            "Bandit",
                            new CharacterBase(
                                    new Attributes(15, 3, 2, 3),
                                    Species.HUMAN,
                                    CharacterClass.ROGUE
                            ),
                            weaponRepository.findById("Dagger")
                                            .orElseThrow(),
                            CharacterDifficulty.EASY
                    ), new CharacterTemplateEntity(
                            "Bandit",
                            new CharacterBase(
                                    new Attributes(15, 3, 2, 3),
                                    Species.ELF,
                                    CharacterClass.ROGUE
                            ),
                            weaponRepository.findById("Shortbow")
                                            .orElseThrow(),
                            CharacterDifficulty.EASY
                    ), new CharacterTemplateEntity(
                            "Bandit",
                            new CharacterBase(
                                    new Attributes(15, 3, 2, 3),
                                    Species.ORC,
                                    CharacterClass.WARRIOR
                            ),
                            weaponRepository.findById("Handaxe")
                                            .orElseThrow(),
                            CharacterDifficulty.EASY
                    ),

                    new CharacterTemplateEntity(
                            "Orc Warrior",
                            new CharacterBase(
                                    new Attributes(25, 5, 3, 2),
                                    Species.ORC,
                                    CharacterClass.WARRIOR
                            ),
                            weaponRepository.findById("Battleaxe")
                                            .orElseThrow(),
                            CharacterDifficulty.MEDIUM
                    ), new CharacterTemplateEntity(
                            "Dark Elf",
                            new CharacterBase(
                                    new Attributes(18, 4, 3, 4),
                                    Species.ELF,
                                    CharacterClass.RANGER
                            ),
                            weaponRepository.findById("Longbow")
                                            .orElseThrow(),
                            CharacterDifficulty.MEDIUM
                    ), new CharacterTemplateEntity(
                            "Zombie",
                            new CharacterBase(
                                    new Attributes(20, 3, 1, 1),
                                    Species.UNDEAD,
                                    CharacterClass.UNDEAD
                            ),
                            weaponRepository.findById("Smash")
                                            .orElseThrow(),
                            CharacterDifficulty.MEDIUM
                    ), new CharacterTemplateEntity(
                            "Wolf",
                            new CharacterBase(
                                    new Attributes(20, 4, 2, 4),
                                    Species.BEAST,
                                    CharacterClass.BEAST
                            ),
                            weaponRepository.findById("Bite")
                                            .orElseThrow(),
                            CharacterDifficulty.MEDIUM
                    ), new CharacterTemplateEntity(
                            "Dark Mage",
                            new CharacterBase(
                                    new Attributes(15, 6, 1, 3),
                                    Species.HUMAN,
                                    CharacterClass.MAGE
                            ),
                            weaponRepository.findById("Dark Magic")
                                            .orElseThrow(),
                            CharacterDifficulty.MEDIUM
                    ), new CharacterTemplateEntity(
                            "Dark Mage",
                            new CharacterBase(
                                    new Attributes(15, 6, 1, 3),
                                    Species.TIEFLING,
                                    CharacterClass.MAGE
                            ),
                            weaponRepository.findById("Dark Magic")
                                            .orElseThrow(),
                            CharacterDifficulty.MEDIUM
                    ),

                    new CharacterTemplateEntity(
                            "Troll",
                            new CharacterBase(
                                    new Attributes(40, 6, 4, 1),
                                    Species.CONSTRUCT,
                                    CharacterClass.MONSTER
                            ),
                            weaponRepository.findById("Smash")
                                            .orElseThrow(),
                            CharacterDifficulty.HARD
                    ), new CharacterTemplateEntity(
                            "Werewolf",
                            new CharacterBase(
                                    new Attributes(35, 6, 3, 4),
                                    Species.BEAST,
                                    CharacterClass.BEAST
                            ),
                            weaponRepository.findById("Claws")
                                            .orElseThrow(),
                            CharacterDifficulty.HARD
                    ), new CharacterTemplateEntity(
                            "Demon",
                            new CharacterBase(
                                    new Attributes(35, 7, 4, 3),
                                    Species.DEMON,
                                    CharacterClass.DEMON
                            ),
                            weaponRepository.findById("Dark Magic")
                                            .orElseThrow(),
                            CharacterDifficulty.HARD
                    ), new CharacterTemplateEntity(
                            "Fire Drake",
                            new CharacterBase(
                                    new Attributes(40, 7, 4, 3),
                                    Species.DRAGONBORN,
                                    CharacterClass.MONSTER
                            ),
                            weaponRepository.findById("Fire Breath")
                                            .orElseThrow(),
                            CharacterDifficulty.HARD
                    ),

                    new CharacterTemplateEntity(
                            "Dragon",
                            new CharacterBase(
                                    new Attributes(80, 10, 7, 3),
                                    Species.DRAGONBORN,
                                    CharacterClass.MONSTER
                            ),
                            weaponRepository.findById("Fire Breath")
                                            .orElseThrow(),
                            CharacterDifficulty.BOSS
                    ), new CharacterTemplateEntity(
                            "Lich",
                            new CharacterBase(
                                    new Attributes(60, 10, 5, 3),
                                    Species.UNDEAD,
                                    CharacterClass.UNDEAD
                            ),
                            weaponRepository.findById("Dark Magic")
                                            .orElseThrow(),
                            CharacterDifficulty.BOSS
                    ), new CharacterTemplateEntity(
                            "Demon Lord",
                            new CharacterBase(
                                    new Attributes(70, 10, 6, 4),
                                    Species.DEMON,
                                    CharacterClass.DEMON
                            ),
                            weaponRepository.findById("Dark Magic")
                                            .orElseThrow(),
                            CharacterDifficulty.BOSS
                    )
            ));
        }
    }
}
