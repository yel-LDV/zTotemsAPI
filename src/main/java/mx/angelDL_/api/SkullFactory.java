package mx.angelDL_.api;

import org.bukkit.inventory.ItemStack;

import java.util.List;

public interface SkullFactory {
    ItemStack createSkull(String displayName, String texture, boolean glow, List<String> lore);
}
