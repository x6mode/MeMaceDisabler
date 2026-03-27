package me.com.meMaceDisabler;

import me.com.meMaceDisabler.events.EntityDamageEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class MeMaceDisabler extends JavaPlugin {

    @Override
    public void onEnable() {
        getServer()
                .getPluginManager()
                .registerEvents(new EntityDamageEvent(), this);

        getLogger()
                .info("Плагин успешно запущен!");
    }

    @Override
    public void onDisable() {
        getLogger()
                .info("Плагин успешно остановлен!");
    }
}
