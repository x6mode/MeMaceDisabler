package me.com.meMaceDisabler.events;

import org.bukkit.Material;
import org.bukkit.damage.DamageSource;
import org.bukkit.damage.DamageType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

public class EntityDamageEvent implements Listener {
    @EventHandler
    public void PlayerDamagePlayer(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player attacker)) return;
        if (!(event.getEntity() instanceof Player victim)) return;

        ItemStack attackerMainHand = attacker.getActiveItem();

        if (attackerMainHand.getType() == Material.MACE) {
            double finalDamage = event.getFinalDamage();

            DamageSource damageSource = DamageSource
                    .builder(DamageType.MACE_SMASH)
                    .build();

            attacker.damage(finalDamage, damageSource);
            victim.damage(finalDamage * 0.10, damageSource);
        }
    }
}
