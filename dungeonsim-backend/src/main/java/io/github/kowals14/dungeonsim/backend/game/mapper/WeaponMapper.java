package io.github.kowals14.dungeonsim.backend.game.mapper;

import io.github.kowals14.dungeonsim.backend.game.entity.WeaponEntity;
import io.github.kowals14.dungeonsim.backend.game.model.Weapon;
import org.springframework.stereotype.Component;

@Component
public class WeaponMapper {
    public WeaponEntity toWeaponEntity(Weapon weapon) {
        return new WeaponEntity(
                weapon.getName(),
                weapon.getHitDie().getSides(),
                weapon.getDmgDie().getSides(),
                weapon.getType(),
                weapon.getRange()
        );
    }

    public Weapon toWeaponModel(WeaponEntity weaponEntity) {
        return new Weapon(
                weaponEntity.getName(),
                weaponEntity.getHitDieSides(),
                weaponEntity.getDmgDieSides(),
                weaponEntity.getType(),
                weaponEntity.getRange()
        );
    }
}
