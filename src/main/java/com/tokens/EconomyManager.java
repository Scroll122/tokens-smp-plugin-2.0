package com.tokens;

import net.milkbowl.vault.economy.Economy;
import net.milkbowl.vault.economy.EconomyResponse;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.plugin.ServicePriority;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.Map;

public class EconomyManager implements Economy {
    private final Map<String, Double> balances = new HashMap<>();

    public EconomyManager(JavaPlugin plugin) {
        Bukkit.getServicesManager().register(Economy.class, this, plugin, ServicePriority.Highest);
    }

    @Override public boolean isEnabled() { return true; }
    @Override public String getName() { return "TokensEconomy"; }
    @Override public boolean hasBankSupport() { return false; }
    @Override public int fractionalDigits() { return 2; }
    @Override public String format(double v) { return String.format("%.2f", v); }
    @Override public String currencyNamePlural() { return "монет"; }
    @Override public String currencyNameSingular() { return "монета"; }

    @Override
    public boolean hasAccount(String playerName) { return true; }
    @Override
    public boolean hasAccount(OfflinePlayer player) { return true; }
    @Override
    public boolean hasAccount(String playerName, String worldName) { return true; }
    @Override
    public boolean hasAccount(OfflinePlayer player, String worldName) { return true; }

    @Override
    public double getBalance(String playerName) { return balances.getOrDefault(playerName, 0.0); }
    @Override
    public double getBalance(OfflinePlayer player) { return getBalance(player.getName()); }
    @Override
    public double getBalance(String playerName, String world) { return getBalance(playerName); }
    @Override
    public double getBalance(OfflinePlayer player, String world) { return getBalance(player); }

    @Override
    public boolean has(String playerName, double amount) { return getBalance(playerName) >= amount; }
    @Override
    public boolean has(OfflinePlayer player, double amount) { return has(player.getName(), amount); }
    @Override
    public boolean has(String playerName, String worldName, double amount) { return has(playerName, amount); }
    @Override
    public boolean has(OfflinePlayer player, String worldName, double amount) { return has(player, amount); }

    @Override
    public EconomyResponse withdrawPlayer(String playerName, double amount) {
        if (!has(playerName, amount)) return new EconomyResponse(0, getBalance(playerName), EconomyResponse.ResponseType.FAILURE, "Недостаточно средств");
        balances.put(playerName, getBalance(playerName) - amount);
        return new EconomyResponse(amount, getBalance(playerName), EconomyResponse.ResponseType.SUCCESS, null);
    }
    @Override
    public EconomyResponse withdrawPlayer(OfflinePlayer player, double amount) { return withdrawPlayer(player.getName(), amount); }
    @Override
    public EconomyResponse withdrawPlayer(String playerName, String worldName, double amount) { return withdrawPlayer(playerName, amount); }
    @Override
    public EconomyResponse withdrawPlayer(OfflinePlayer player, String worldName, double amount) { return withdrawPlayer(player, amount); }

    @Override
    public EconomyResponse depositPlayer(String playerName, double amount) {
        balances.put(playerName, getBalance(playerName) + amount);
        return new EconomyResponse(amount, getBalance(playerName), EconomyResponse.ResponseType.SUCCESS, null);
    }
    @Override
    public EconomyResponse depositPlayer(OfflinePlayer player, double amount) { return depositPlayer(player.getName(), amount); }
    @Override
    public EconomyResponse depositPlayer(String playerName, String worldName, double amount) { return depositPlayer(playerName, amount); }
    @Override
    public EconomyResponse depositPlayer(OfflinePlayer player, String worldName, double amount) { return depositPlayer(player, amount); }

    // Заглушки для банков (нам они не нужны, но Vault их требует)
    @Override public EconomyResponse createBank(String name, String player) { return new EconomyResponse(0, 0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "Банки отключены"); }
    @Override public EconomyResponse createBank(String name, OfflinePlayer player) { return createBank(name, player.getName()); }
    @Override public EconomyResponse deleteBank(String name) { return new EconomyResponse(0, 0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "Банки отключены"); }
    @Override public EconomyResponse bankBalance(String name) { return new EconomyResponse(0, 0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "Банки отключены"); }
    @Override public EconomyResponse bankHas(String name, double amount) { return new EconomyResponse(0, 0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "Банки отключены"); }
    @Override public EconomyResponse bankWithdraw(String name, double amount) { return new EconomyResponse(0, 0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "Банки отключены"); }
    @Override public EconomyResponse bankDeposit(String name, double amount) { return new EconomyResponse(0, 0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "Банки отключены"); }
    @Override public EconomyResponse isBankOwner(String name, String playerName) { return new EconomyResponse(0, 0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "Банки отключены"); }
    @Override public EconomyResponse isBankOwner(String name, OfflinePlayer player) { return isBankOwner(name, player.getName()); }
    @Override public EconomyResponse isBankMember(String name, String playerName) { return new EconomyResponse(0, 0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "Банки отключены"); }
    @Override public EconomyResponse isBankMember(String name, OfflinePlayer player) { return isBankMember(name, player.getName()); }
    @Override public java.util.List<String> getBanks() { return java.util.Collections.emptyList(); }
}
