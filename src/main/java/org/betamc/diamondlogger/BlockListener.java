package org.betamc.diamondlogger;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;

public class BlockListener implements Listener {

    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void onBlockBreak(BlockBreakEvent event) {
        OreType oreType = OreType.getByMaterial(event.getBlock().getType());
        if (oreType == null) {
            return;
        }

        Player player = event.getPlayer();
        DiamondLogger.getInstance().getLoggedPlayers()
                .computeIfAbsent(player.getUniqueId(), _ -> new LoggedPlayer(player))
                .incrementOreMined(oreType);
    }
}
