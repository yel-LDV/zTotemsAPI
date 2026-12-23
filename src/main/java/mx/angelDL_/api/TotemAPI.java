package mx.angelDL_.api;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public interface TotemAPI {
    TotemManager getTotemManager();

    Totem getEquippedTotem(Player player);
    String getEquippedTotemId(Player player);
    boolean hasTotemEquipped(Player player);
    boolean hasTotemEquipped(Player player, String totemId);
    ItemStack getEquippedTotemItem(Player player);

    /**
     * Returns the registered API, or {@code null} before zTotems is enabled or after it is disabled.
     */
    static TotemAPI get() {
        return TotemAPIProvider.getAPI();
    }
}
