package mx.angelDL_.api.ability;

import org.bukkit.potion.PotionEffectType;

public enum EffectType {
    SPEED("SPEED"),
    JUMP("JUMP", "JUMP_BOOST"),
    INVISIBILITY("INVISIBILITY"),
    STRENGTH("STRENGTH", "INCREASE_DAMAGE"),
    REGENERATION("REGENERATION"),
    FIRE_RESISTANCE("FIRE_RESISTANCE"),
    WATER_BREATHING("WATER_BREATHING"),
    NIGHT_VISION("NIGHT_VISION"),
    SATURATION("SATURATION"),
    HEALTH_BOOST("HEALTH_BOOST"),
    RESISTANCE("RESISTANCE", "DAMAGE_RESISTANCE"),
    BLAST_PROTECTION("RESISTANCE", "DAMAGE_RESISTANCE");

    private final PotionEffectType bukkitType;

    EffectType(String... names) {
        this.bukkitType = resolveBukkitType(names);
    }

    private static PotionEffectType resolveBukkitType(String... names) {
        for (String name : names) {
            try {
                Object value = PotionEffectType.class.getField(name).get(null);
                if (value instanceof PotionEffectType) return (PotionEffectType) value;
            } catch (ReflectiveOperationException ignored) {
                // This effect name is not exposed as a field in this Bukkit version.
            }
            PotionEffectType type = PotionEffectType.getByName(name);
            if (type != null) return type;
        }
        return null;
    }

    public PotionEffectType getBukkitType() {
        return bukkitType;
    }

    public static EffectType fromBukkit(PotionEffectType type) {
        for (EffectType et : values()) {
            if (et.bukkitType != null && et.bukkitType.equals(type)) {
                return et;
            }
        }
        return null;
    }
}