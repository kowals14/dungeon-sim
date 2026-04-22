package io.github.kowals14.dungeonsim.backend.game.entity;

import io.github.kowals14.dungeonsim.shared.enums.WeaponType;
import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Value;

@Entity
@Table(name = "weapon")
public class WeaponEntity {
    @Id
    @Column(name = "weapon_name")
    private String name;

    private int hitDieSides;

    private int dmgDieSides;

    @Enumerated(EnumType.STRING)
    private WeaponType type;

    private int range;

    public WeaponEntity() {
        this.name = "Fists";
        this.hitDieSides = 1;
        this.dmgDieSides = 1;
        this.type = WeaponType.UNARMED;
        this.range = 1;
    }

    public WeaponEntity(String name, int hitDieSides, int dmgDieSides, WeaponType type, int range) {
        this.name = name;
        this.hitDieSides = hitDieSides;
        this.dmgDieSides = dmgDieSides;
        this.type = type;
        this.range = range;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHitDieSides() {
        return hitDieSides;
    }

    public void setHitDieSides(int hitDieSides) {
        this.hitDieSides = hitDieSides;
    }

    public int getDmgDieSides() {
        return dmgDieSides;
    }

    public void setDmgDieSides(int dmgDieSides) {
        this.dmgDieSides = dmgDieSides;
    }

    public WeaponType getType() {
        return type;
    }

    public void setType(WeaponType type) {
        this.type = type;
    }

    public int getRange() {
        return range;
    }

    public void setRange(int range) {
        this.range = range;
    }
}
