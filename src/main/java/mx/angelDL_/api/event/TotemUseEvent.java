package mx.angelDL_.api.event;

import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import mx.angelDL_.api.Totem;

public class TotemUseEvent extends Event implements Cancellable {
    private static final HandlerList handlers = new HandlerList();

    private final Player player;
    private final Totem totem;
    private final UseReason reason;
    private boolean cancelled;

    public enum UseReason {
        EQUIP,
        ACTIVATE_ABILITY
    }

    public TotemUseEvent(Player player, Totem totem, UseReason reason) {
        this.player = player;
        this.totem = totem;
        this.reason = reason;
        this.cancelled = false;
    }

    public Player getPlayer() {
        return player;
    }

    public Totem getTotem() {
        return totem;
    }

    public UseReason getReason() {
        return reason;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancelled = cancel;
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }
}