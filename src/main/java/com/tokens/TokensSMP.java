package com.tokens;

import org.bukkit.plugin.java.JavaPlugin;

public class TokensSMP extends JavaPlugin {

    private EconomyManager economyManager;

    @Override
    public void onEnable() {
        // Инициализируем нашу экономику
        this.economyManager = new EconomyManager(this);
        
        getLogger().info("TokensSMP успешно запущен! Экономика подключена.");
    }

    @Override
    public void onDisable() {
        getLogger().info("TokensSMP выключен.");
    }

    public EconomyManager getEconomyManager() {
        return economyManager;
    }
}
