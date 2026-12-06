package net.okocraft.timedperms.event;

import net.luckperms.api.node.types.PermissionNode;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public class TimedPermissionCountEvent extends TimedPermissionModifyEvent {

    private static final HandlerList handlers = new HandlerList();

    public TimedPermissionCountEvent(UUID userUid, PermissionNode permission, int previousSeconds, int newSeconds) {
        super(userUid, permission, previousSeconds, newSeconds);
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return handlers;
    }

    @NotNull
    public static HandlerList getHandlerList() {
        return handlers;
    }
}
