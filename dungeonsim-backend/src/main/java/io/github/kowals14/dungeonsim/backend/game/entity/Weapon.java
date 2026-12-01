package io.github.kowals14.dungeonsim.backend.game.entity;

import io.github.kowals14.dungeonsim.backend.game.utility.Dice;
import io.github.kowals14.dungeonsim.backend.game.enums.WeaponType;
import jakarta.persistence.*;

@Entity
@Table (name = "weapon")
public class Weapon {
    @Id
    @Column (name = "weapon_name")
    private String name;

    private int hitDieSides;
    private int dmgDieSides;

    @Transient
    private Dice hitDie = new Dice(hitDieSides);

    @Transient
    private Dice dmgDie = new Dice(dmgDieSides);

    @Enumerated (EnumType.STRING)
    private WeaponType type;

    private int range;

    public Weapon() {
        this.name = "Fists";
        this.hitDieSides = 1;
        this.dmgDieSides = 1;
        this.type = WeaponType.UNARMED;
        this.range = 1;
    }

    public Weapon(
            String name,
            int hitDieSides,
            int dmgDieSides,
            WeaponType type,
            int range
    ) {
        this.name = name;
        this.hitDieSides = hitDieSides;
        this.dmgDieSides = dmgDieSides;
        this.type = type;
        this.range = range;
    }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public Dice getHitDie() { return hitDie; }

    public void setHitDie(Dice hitDie) {
        this.hitDie = hitDie;
    }

    public Dice getDmgDie() { return dmgDie; }

    public void setDmgDie(Dice dmgDie) {
        this.dmgDie = dmgDie;
    }

    public int getHitDieSides() { return hitDieSides; }

    public void setHitDieSides(int hitDieSides) { this.hitDieSides = hitDieSides; }

    public int getDmgDieSides() { return dmgDieSides; }

    public void setDmgDieSides(int dmgDieSides) { this.dmgDieSides = dmgDieSides; }

    public WeaponType getType() { return type; }

    public void setType(WeaponType type) { this.type = type; }

    public int getRange() { return range; }

    public void setRange(int range) { this.range = range; }

    @PostLoad
    private void onLoad() {
        hitDie = new Dice(hitDieSides);
        dmgDie = new Dice(dmgDieSides);
    }

    @Override
    public String toString() {
        return name + " ([" + type + "] Range: " + range + " tile(s) HitDie: d" +
               hitDie.getSides() + " DamageDie: d" + dmgDie.getSides() + ")";
    }
}
