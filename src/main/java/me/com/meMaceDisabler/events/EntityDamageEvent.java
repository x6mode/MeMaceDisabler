package me.com.meMaceDisabler.events;

import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

public class EntityDamageEvent implements Listener {
    @EventHandler
    public void PlayerDamagePlayer(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player attacker)) return;
        if (event.getEntity().getType() != EntityType.PLAYER) return;

        ItemStack attackerMainHand = attacker
                .getInventory()
                .getItemInMainHand();

        if (attackerMainHand.getType() == Material.MACE) {
            event.setCancelled(true);
            attacker.sendActionBar(
                    Component.text("§cБить булавой игроков запрещено")
            );
        }
    }
}
