package myskins;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;

public final class Config {
    /** 0 = обычный меч */
    public static int sword = 0;
    public static final int SWORDS = 8;
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("myskins.txt");

    public static void load() {
        try {
            if (Files.exists(FILE)) sword = Integer.parseInt(Files.readString(FILE).trim());
        } catch (IOException | NumberFormatException e) {
            sword = 0;
        }
        if (sword < 0 || sword > SWORDS) sword = 0;
    }

    public static void setSword(int value) {
        sword = value;
        try {
            Files.writeString(FILE, Integer.toString(value));
        } catch (IOException e) {
            System.err.println("MySkins: " + e.getMessage());
        }
    }
}
