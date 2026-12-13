package net.storryteller.enchantMaker.internal.commands;

import net.storryteller.enchantMaker.EnchantMaker;
import net.storryteller.enchantMaker.api.EnchantmentCreator;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.util.StringUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

import static net.storryteller.enchantMaker.EnchantMaker.*;

public class EnchantmentCommand implements CommandExecutor, TabCompleter {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {

        if (args.length == 0) {
            return false;
        }

        if (args[0].equalsIgnoreCase("gui")) {
            if (!(sender instanceof Player player)) {
                EnchantMaker.getInstance().getSLF4JLogger().info(
                    RESET + RED +
                    "\n Enchant Maker GUI can only be opened in game!" +
                    RESET
                );
                return true;
            }
            openEnchantmentEditorGUI(player);
        } else if (args[0].equalsIgnoreCase("create")) {
            if (args[1] == null || args[1].length() < 3) {
                sender.sendMessage(
                    RESET + YELLOW +
                    "\n Enchantment nam cannot be less that 3 characters" +
                    RESET
                );
                return true;
            }
            if (EnchantmentCreator.createNewEnchantment(args[1])) {
                sender.sendMessage(
                    RESET + GREEN +
                    "\n Enchantment : " + YELLOW + args[1] + GREEN + " created" +
                    RESET
                );
                return true;
            }
        }

        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (args.length == 1) {
            List<String> options = List.of("gui", "create");
            return StringUtil.copyPartialMatches(args[0], options, new ArrayList<>());
        }
        if (args.length == 2) {
            if (args[0].equalsIgnoreCase("create")) {
                List<String> options = List.of("<name>");
                return StringUtil.copyPartialMatches(args[1], options, new ArrayList<>());
            }
        }
        if (args.length == 3) {
            if (args[0].equalsIgnoreCase("create")) {
                List<String> options = List.of("<name>");
                return StringUtil.copyPartialMatches(args[1], options, new ArrayList<>());
            }
        }
        return List.of();
    }

    private void openEnchantmentEditorGUI(Player player) {

    }
}
