package net.storryteller.enchantMaker.api;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.storryteller.enchantMaker.api.enums.EnchantTriggers;
import net.storryteller.enchantMaker.internal.ReadEnchantments;
import org.bukkit.plugin.Plugin;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;

import static net.storryteller.enchantMaker.EnchantMaker.*;

public class EnchantmentCreator {
    private static Plugin instance;
    public static Path enchantmentPath;

    private static File file;
    private static Gson gson;

    public static void instantiate(Plugin plugin) {
        instance = plugin;
        enchantmentPath = instance.getDataFolder().toPath().resolve("enchants");

        try {
            Files.createDirectories(enchantmentPath);
            ReadEnchantments.loadFiles(enchantmentPath);
        } catch (IOException e) {
            instance.getSLF4JLogger().info(
                RESET + RED +
                "\n Failed to setup or read data folder : " +  YELLOW + e.getMessage() +
                RESET
            );
        }
    }

    public static boolean createNewEnchantment(String name) {
        file = new File(String.valueOf(enchantmentPath), name);
        gson = new GsonBuilder().setPrettyPrinting().create();

        EnchantmentData enchantData = new EnchantmentData(name, 3,
                Collections.singletonList(EnchantTriggers.CLICK));
        save(enchantData);

        return file.exists();
    }

    public static void save(Object data) {
        try (FileWriter writer = new FileWriter(file)) {
            gson.toJson(data, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static EnchantmentData getEnchantData(String name) {
        File file = new File(instance.getDataFolder(), name);

        if (!file.exists()) {
            return null;
        }

        try (Reader reader = new FileReader(file)) {
            return gson.fromJson(reader, EnchantmentData.class);
        } catch (IOException e) {
            instance.getLogger().severe("Failed to load " + name);
            e.printStackTrace();
            return null;
        }
    }
}
