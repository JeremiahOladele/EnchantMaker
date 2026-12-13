package net.storryteller.enchantMaker.api;

import org.bukkit.plugin.Plugin;

public class LogHelper {

    public static String RESET = "\u001B[0m";
    public static String GREEN = "\u001B[32m";
    public static String YELLOW = "\u001B[33m";
    public static String RED = "\u001B[31m";

    private static Plugin instance;

    public static void instantiate(Plugin plugin) {
        instance = plugin;
    }

    public void sendWaring(String message) {
        instance.getSLF4JLogger().info(
            RESET + YELLOW +
            "\n " + message +
            RESET
        );
    }

    public void sendError(String message) {
        instance.getSLF4JLogger().info(
            RESET + RED +
            "\n " + message +
            RESET
        );
    }

    public void sendNotice(String message) {

    }

    public void sendSuccess(String message) {
        instance.getSLF4JLogger().info(
            RESET + GREEN +
            "\n " + message +
            RESET
        );
    }

    public void sendFail(String message) {

    }
}
