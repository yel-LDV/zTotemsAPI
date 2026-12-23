package mx.angelDL_.api;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Collection;
import java.util.List;

public interface TotemManager {
    Totem getTotem(String id);
    Collection<Totem> getTotems();
    Totem createTotem(String id, String displayName, String texture, boolean glow, List<String> lore);
    Totem createTotem(String id, String displayName, String texture, boolean glow, List<String> lore, mx.angelDL_.api.ability.TotemAbility ability);
    void deleteTotem(String id);
    void modifyTotem(String id, String displayName, String texture, boolean glow, List<String> lore);
    /** Applies only fields set in {@code data}; an unset glow value remains unchanged. */
    void modifyTotem(String id, TotemData data);
    void modifyTotemAbility(String id, mx.angelDL_.api.ability.TotemAbility ability);
    void modifyTotemHandItem(String id, String handItem);
    void modifyTotemHeadName(String id, String headName);
    void modifyTotemHologram(String id, List<String> lines);

    /** For each piece: null = don't change, empty string = remove, otherwise "MATERIAL[:data]". */
    void modifyTotemArmor(String id, String chestplate, String leggings, String boots);
    /** Returns null if the source is missing or the destination ID already exists. */
    Totem renameTotem(String oldId, String newId);
    /** Checks for an item created by {@link #getTotemItem(String)}. */
    boolean isTotem(ItemStack item);
    Totem getTotemFromItem(ItemStack item);
    ItemStack getTotemItem(String id);
    void reloadTotems();
    void registerSkullFactory(SkullFactory factory);
}
