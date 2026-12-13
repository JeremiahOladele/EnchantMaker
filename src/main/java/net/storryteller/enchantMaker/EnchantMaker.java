package net.storryteller.enchantMaker;

import net.storryteller.enchantMaker.api.EnchantmentCreator;
import net.storryteller.enchantMaker.api.LogHelper;
import net.storryteller.enchantMaker.internal.commands.EnchantmentCommand;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.PluginCommand;
import org.bukkit.command.TabCompleter;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public final class EnchantMaker extends JavaPlugin {

    public static Plugin instance;

    public static String RESET = "\u001B[0m";
    public static String GREEN = "\u001B[32m";
    public static String YELLOW = "\u001B[33m";
    public static String RED = "\u001B[31m";

    @Override
    public void onEnable() {

        instance = this;

        getSLF4JLogger().info(
            RESET + GREEN +
            "\n ------------------------------" +
            "\n Enchant Maker Plugin Enabled!" +
            "\n ------------------------------" +
            RESET
        );

        registerClasses();
        registerCommands();
    }

    @Override
    public void onDisable() {
        getSLF4JLogger().info(
            RESET + RED +
            "\n ------------------------------" +
            "\n Enchant Maker Plugin Disabled!" +
            "\n ------------------------------" +
            RESET
        );

        instance = null;
    }

    public static Plugin getInstance() {
        return instance;
    }

    public void registerClasses() {
        EnchantmentCreator.instantiate(this);
        LogHelper.instantiate(this);
    }

    private void registerCommands() {
        registerCommand(new EnchantmentCommand(), new EnchantmentCommand(), "enchantsys");
    }

    private void registerCommand(CommandExecutor executor, TabCompleter completer, String name) {
        PluginCommand command = this.getCommand(name);
        if (command != null) {
            command.setExecutor(executor);
            command.setTabCompleter(completer);
        } else {
            getSLF4JLogger().info(
                   RESET + YELLOW +
                    "\n Failed to register command : " + name +
                    RESET
            );
        }
    }
}
