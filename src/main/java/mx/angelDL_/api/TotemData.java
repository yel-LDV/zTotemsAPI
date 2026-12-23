package mx.angelDL_.api;

import mx.angelDL_.api.ability.TotemAbility;

import java.util.List;

public class TotemData {
    private String id;
    private String displayName;
    private String textureBase64;
    private boolean glow;
    private boolean glowSet;
    private List<String> lore;
    private TotemAbility ability;
    private String handItem;
    private String headName;
    private List<String> hologram;
    private String chestplate;
    private String leggings;
    private String boots;

    public TotemData() {}

    public TotemData(String id, String displayName, String texture, boolean glow, List<String> lore, TotemAbility ability) {
        this.id = id;
        this.displayName = displayName;
        this.textureBase64 = texture;
        this.glow = glow;
        this.glowSet = true;
        this.lore = lore;
        this.ability = ability;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getDisplayName() { return displayName; }
    public void setDisplayName(String displayName) { this.displayName = displayName; }

    public String getTextureBase64() { return textureBase64; }
    public void setTextureBase64(String textureBase64) { this.textureBase64 = textureBase64; }

    /** Returns the glow value; use {@link #hasGlow()} to distinguish unset from false. */
    public boolean isGlow() { return glow; }
    public void setGlow(boolean glow) {
        this.glow = glow;
        this.glowSet = true;
    }
    /** Returns whether the glow value was explicitly set; otherwise a partial update leaves it unchanged. */
    public boolean hasGlow() { return glowSet; }

    public List<String> getLore() { return lore; }
    public void setLore(List<String> lore) { this.lore = lore; }

    public TotemAbility getAbility() { return ability; }
    public void setAbility(TotemAbility ability) { this.ability = ability; }

    /** "MATERIAL" or "MATERIAL:data". Null = don't change; empty string = remove. */
    public String getHandItem() { return handItem; }
    public void setHandItem(String handItem) { this.handItem = handItem; }

    /** Name above the floating head. Null = don't change; empty string = reset to display name. */
    public String getHeadName() { return headName; }
    public void setHeadName(String headName) { this.headName = headName; }

    /** Hologram lines above the head. Null = don't change; empty list = remove. */
    public List<String> getHologram() { return hologram; }
    public void setHologram(List<String> hologram) { this.hologram = hologram; }

    /** Armor pieces ("MATERIAL[:data]"). Null = don't change; empty string = remove. */
    public String getChestplate() { return chestplate; }
    public void setChestplate(String chestplate) { this.chestplate = chestplate; }
    public String getLeggings() { return leggings; }
    public void setLeggings(String leggings) { this.leggings = leggings; }
    public String getBoots() { return boots; }
    public void setBoots(String boots) { this.boots = boots; }
}
