package me.com.meMaceDisabler;

import me.com.meMaceDisabler.events.EntityDamageEvent;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class MeMaceDisabler extends JavaPlugin {

    @Override
    public void onEnable() {
        Bukkit
                .getServer()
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
