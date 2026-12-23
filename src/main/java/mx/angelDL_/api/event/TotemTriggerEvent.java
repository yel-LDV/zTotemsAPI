package mx.angelDL_.api.event;

import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import mx.angelDL_.api.Totem;
import mx.angelDL_.api.TotemType;
import mx.angelDL_.api.ability.TotemAbility;

import java.util.List;

public class TotemTriggerEvent extends Event implements Cancellable {
    private static final HandlerList handlers = new HandlerList();

    private final Player player;
    private final String totemId;
    private final String displayName;
    private final List<String> lore;
    private final TotemAbility ability;
    private final TotemType type;
    private final int remainingCooldownTicks;
    private final int remainingGlobalTicks;
    private boolean cancelled;

    public TotemTriggerEvent(Player player, Totem totem, int remainingCooldownTicks, int remainingGlobalTicks) {
        this.player = player;
        this.totemId = totem.getId();
        this.displayName = totem.getDisplayName();
        this.lore = totem.getLore();
        this.ability = totem.getAbility();
        this.type = totem.getType();
        this.remainingCooldownTicks = remainingCooldownTicks;
        this.remainingGlobalTicks = remainingGlobalTicks;
    }

    public Player getPlayer() { return player; }
    public String getTotemId() { return totemId; }
    public String getDisplayName() { return displayName; }
    public List<String> getLore() { return lore; }
    public TotemAbility getAbility() { return ability; }
    public TotemType getType() { return type; }
    public int getRemainingCooldownTicks() { return remainingCooldownTicks; }
    public int getRemainingGlobalTicks() { return remainingGlobalTicks; }

    @Override
    public boolean isCancelled() { return cancelled; }

    @Override
    public void setCancelled(boolean cancelled) { this.cancelled = cancelled; }

    @Override
    public HandlerList getHandlers() { return handlers; }

    public static HandlerList getHandlerList() { return handlers; }
}
