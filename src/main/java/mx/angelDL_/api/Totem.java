package mx.angelDL_.api;

import mx.angelDL_.api.ability.TotemAbility;

import java.util.List;

public interface Totem {
    String getId();
    String getDisplayName();
    String getTextureBase64();
    boolean isGlow();
    List<String> getLore();
    TotemAbility getAbility();
    TotemType getType();

    /**
     * Item shown in the totem armor stand's hand, as "MATERIAL" or "MATERIAL:data".
     * Null or empty means no hand item.
     */
    String getHandItem();

    /**
     * Name shown above the floating head ('&' color codes supported).
     * Null means fall back to the display name; empty string hides the name.
     */
    String getHeadName();

    /**
     * Hologram lines stacked above the floating head ('&' color codes
     * supported, first line on top). Null or empty means no hologram.
     */
    List<String> getHologram();

    /** Armor pieces worn by the armor stand, as "MATERIAL" or "MATERIAL:data". Null/empty = none. */
    String getChestplate();
    String getLeggings();
    String getBoots();
}
