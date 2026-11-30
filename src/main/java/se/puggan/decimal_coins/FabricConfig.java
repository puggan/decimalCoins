package se.puggan.decimal_coins;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.storage.LevelResource;

/**
 * The settings on Fabric, as small JSON files (Forge and NeoForge use their own config system):
 * config/decimal_coins.json has split_recipes (read at startup and on /reload, since the recipes load before any
 * world), and serverconfig/decimal_coins.json in the world folder has coin_model, like Forge's server config.
 * Missing files and keys are written with the defaults.
 */
public final class FabricConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final String FILE = DecimalCoins.MOD_ID + ".json";

    private FabricConfig() {
    }

    public static SplitRecipes splitRecipes() {
        JsonObject json = read(FabricLoader.getInstance().getConfigDir().resolve(FILE));
        SplitRecipes value = SplitRecipes.IF_POLYMORPH;
        try {
            value = SplitRecipes.valueOf(json.get("split_recipes").getAsString().toUpperCase(java.util.Locale.ROOT));
        } catch (RuntimeException e) {
            json.addProperty("split_recipes", value.name());
            json.addProperty("split_recipes_comment", SplitRecipes.COMMENT);
            write(FabricLoader.getInstance().getConfigDir().resolve(FILE), json);
        }
        return value;
    }

    public static String coinModel(MinecraftServer server) {
        Path path = server.getWorldPath(LevelResource.ROOT).resolve("serverconfig").resolve(FILE);
        JsonObject json = read(path);
        try {
            String mode = json.get("coin_model").getAsString();
            if (CoinModel.MODES.contains(mode)) {
                return mode;
            }
        } catch (RuntimeException ignored) {
            // missing or not a string: write the default below
        }
        json.addProperty("coin_model", CoinModel.ARABIC);
        json.addProperty("coin_model_comment", "Coin model modes: " + String.join(", ", CoinModel.MODES));
        write(path, json);
        return CoinModel.ARABIC;
    }

    private static JsonObject read(Path path) {
        try {
            if (Files.exists(path)) {
                JsonObject json = GSON.fromJson(Files.readString(path), JsonObject.class);
                if (json != null) {
                    return json;
                }
            }
        } catch (IOException | JsonParseException e) {
            DecimalCoins.LOGGER.warn("Could not read {}, using the defaults: {}", path, e.getMessage());
        }
        return new JsonObject();
    }

    private static void write(Path path, JsonObject json) {
        try {
            Files.createDirectories(path.getParent());
            Files.writeString(path, GSON.toJson(json));
        } catch (IOException e) {
            DecimalCoins.LOGGER.warn("Could not write {}: {}", path, e.getMessage());
        }
    }
}
