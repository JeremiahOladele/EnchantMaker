package net.storryteller.enchantMaker.internal.commands;

import net.storryteller.enchantMaker.EnchantMaker;
import net.storryteller.enchantMaker.api.EnchantmentCreator;
import net.storryteller.enchantMaker.api.enums.EnchantTriggers;
import net.storryteller.enchantMaker.internal.ReadEnchantments;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.util.StringUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

import static net.storryteller.enchantMaker.EnchantMaker.*;

public class EnchantmentCommand implements CommandExecutor, TabCompleter {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {

        if (args.length == 0) {
            return false;
        }

        if (args[0].equalsIgnoreCase("gui")) {
            if (!(sender instanceof Player player)) {
                EnchantMaker.getInstance().getSLF4JLogger().info("{}{}\n Enchant Maker GUI can only be opened in game!{}", RESET, RED, RESET);
                return true;
            }
            openEnchantmentEditorGUI(player);
        } else if (args[0].equalsIgnoreCase("create")) {
            if (args[1].length() < 3) {
                EnchantMaker.getInstance().getSLF4JLogger().info("{}{}\n Enchantment name cannot be less that 3 characters{}", RESET, YELLOW, RESET);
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
            List<String> options = List.of("gui", "create", "level", "trigger");
            return StringUtil.copyPartialMatches(args[0], options, new ArrayList<>());
        }
        if (args.length == 2) {
            if (args[0].equalsIgnoreCase("create")) {
                List<String> options = List.of("<name>");
                return StringUtil.copyPartialMatches(args[1], options, new ArrayList<>());
            } else if (args[0].equalsIgnoreCase("level")) {
                List<String> options = List.of("get", "set");
                return StringUtil.copyPartialMatches(args[1], options, new ArrayList<>());
            } else if (args[0].equalsIgnoreCase("triggers")) {
                List<String> options = List.of("add", "remove", "get", "set");
                return StringUtil.copyPartialMatches(args[1], options, new ArrayList<>());
            }
        }
        if (args.length == 3) {
            try {
                List<String> options = ReadEnchantments.getFiles(EnchantmentCreator.enchantmentPath);
                return StringUtil.copyPartialMatches(args[3], options, new ArrayList<>());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        if (args.length== 4) {
            if (args[0].equalsIgnoreCase("triggers")) {
                switch (args[2].toLowerCase()) {
                    case "get" -> {
                        try {
                            List<String> options = ReadEnchantments.getFiles(EnchantmentCreator.enchantmentPath);
                            return StringUtil.copyPartialMatches(args[3], options, new ArrayList<>());
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    case "set" -> {
                        List<String> options = List.of(Arrays.toString(EnchantTriggers.values()));
                        return StringUtil.copyPartialMatches(args[3], options, new ArrayList<>());
                    }
                    case "add" -> {
                        EnumSet<EnchantTriggers> missingSet = EnumSet.allOf(EnchantTriggers.class);
                        Objects.requireNonNull(EnchantmentCreator.getEnchantData(args[2])).getTriggers().forEach(missingSet::remove);

                        List<String> options = missingSet.stream()
                                .map(Enum::name)
                                .collect(Collectors.toList());
                        return StringUtil.copyPartialMatches(args[3], options, new ArrayList<>());
                    }
                    case "remove" -> {
                        List<String> options = Objects.requireNonNull(EnchantmentCreator.getEnchantData(args[2])).getTriggers().stream()
                                .map(Enum::name)
                                .collect(Collectors.toList());
                        return StringUtil.copyPartialMatches(args[3], options, new ArrayList<>());
                    }
                }
            }
        }

        return List.of();
    }

    private void openEnchantmentEditorGUI(Player player) {

    }
}
