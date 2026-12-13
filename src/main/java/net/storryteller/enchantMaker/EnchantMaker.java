package net.storryteller.enchantMaker;

import org.bukkit.plugin.java.JavaPlugin;

public final class EnchantMaker extends JavaPlugin {

    public static String RESET = "\u001B[0m";
    public static String GREEN = "\u001B[32m";
    public static String YELLOW = "\u001B[33m";
    public static String RED = "\u001B[31m";

    @Override
    public void onEnable() {

        getSLF4JLogger().info(
                GREEN +
                "\n ------------------------------" +
                "\n Enchant Maker Plugin Enabled!" +
                "\n ------------------------------" +
                RESET
        );
    }

    @Override
    public void onDisable() {
        getSLF4JLogger().info(
                RED +
                "\n ------------------------------" +
                "\n Enchant Maker Plugin Disabled!" +
                "\n ------------------------------" +
                RESET
        );
    }
}
