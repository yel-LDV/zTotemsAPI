package mx.angelDL_.api.event;

import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import mx.angelDL_.api.Totem;

public class TotemEquipEvent extends Event implements Cancellable {
    private static final HandlerList HANDLERS = new HandlerList();
    private final Player player;
    private final Totem totem;
    private boolean cancelled;

    public TotemEquipEvent(Player player, Totem totem) {
        this.player = player;
        this.totem = totem;
    }

    public Player getPlayer() {
        return player;
    }

    public Totem getTotem() {
        return totem;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
