package net.storryteller.enchantMaker.internal;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.apache.logging.log4j.LogManager.getLogger;

public class ReadEnchantments {
    public static void loadFiles(Path folder) throws IOException {
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(folder, "*.yml")) {
            for (Path file : stream) {
                if (Files.isRegularFile(file)) {
                    String content = Files.readString(file, StandardCharsets.UTF_8);
                    getLogger().info("Loaded " + file.getFileName() + " (" + content.length() + " chars)");
                }
            }
        }
    }

    public static List<String> getFiles(Path folder) throws IOException {
        List<String> files = List.of();
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(folder, "*.yml")) {
            for (Path file : stream) {
                if (Files.isRegularFile(file)) {
                    String content = Files.readString(file, StandardCharsets.UTF_8);
                    files.add(file.toString());
                }
            }
            return files;
        }
    }
}
