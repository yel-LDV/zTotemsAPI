package mx.angelDL_.api.event;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import mx.angelDL_.api.Totem;

public class TotemUnequipEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();
    private final Player player;
    private final Totem totem;

    public TotemUnequipEvent(Player player, Totem totem) {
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
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
