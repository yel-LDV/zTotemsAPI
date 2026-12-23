package mx.angelDL_.api.ability;

import org.bukkit.potion.PotionEffectType;

public enum EffectType {
    SPEED(PotionEffectType.SPEED),
    JUMP(PotionEffectType.JUMP),
    INVISIBILITY(PotionEffectType.INVISIBILITY),
    STRENGTH(PotionEffectType.INCREASE_DAMAGE),
    REGENERATION(PotionEffectType.REGENERATION),
    FIRE_RESISTANCE(PotionEffectType.FIRE_RESISTANCE),
    WATER_BREATHING(PotionEffectType.WATER_BREATHING),
    NIGHT_VISION(PotionEffectType.NIGHT_VISION),
    SATURATION(PotionEffectType.SATURATION),
    HEALTH_BOOST(PotionEffectType.HEALTH_BOOST),
    RESISTANCE(PotionEffectType.DAMAGE_RESISTANCE),
    BLAST_PROTECTION(PotionEffectType.DAMAGE_RESISTANCE);

    private final PotionEffectType bukkitType;

    EffectType(PotionEffectType bukkitType) {
        this.bukkitType = bukkitType;
    }

    public PotionEffectType getBukkitType() {
        return bukkitType;
    }

    public static EffectType fromBukkit(PotionEffectType type) {
        for (EffectType et : values()) {
            if (et.bukkitType.equals(type)) {
                return et;
            }
        }
        return null;
    }
}