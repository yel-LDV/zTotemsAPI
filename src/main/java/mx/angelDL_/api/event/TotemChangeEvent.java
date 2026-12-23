package mx.angelDL_.api.event;

import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import mx.angelDL_.api.Totem;

public class TotemChangeEvent extends Event implements Cancellable {
    private static final HandlerList HANDLERS = new HandlerList();
    private final Player player;
    private final Totem previousTotem;
    private final Totem newTotem;
    private boolean cancelled;

    public TotemChangeEvent(Player player, Totem previousTotem, Totem newTotem) {
        this.player = player;
        this.previousTotem = previousTotem;
        this.newTotem = newTotem;
    }

    public Player getPlayer() {
        return player;
    }

    public Totem getPreviousTotem() {
        return previousTotem;
    }

    public Totem getNewTotem() {
        return newTotem;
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
