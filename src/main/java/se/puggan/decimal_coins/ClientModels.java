package se.puggan.decimal_coins;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemModelShaper;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import net.minecraftforge.registries.RegistryObject;

/**
 * Switches the coin item models between the arabic (default), blank and roman variants, per the server config.
 */
@OnlyIn(Dist.CLIENT)
public class ClientModels {
    private static String lastMode = ServerConfig.ARABIC;

    public static void register(IEventBus modEventBus) {
        modEventBus.addListener(ClientModels::registerModels);
        modEventBus.addListener(ClientModels::configLoaded);
    }

    /** The blank and roman models are not referenced by any item, so they must be loaded explicitly. */
    static void registerModels(ModelEvent.RegisterAdditional event) {
        String[] modes = {ServerConfig.BLANK, ServerConfig.ROMAN};
        for (RegistryObject<Item> e : DecimalCoins.ITEMS.getEntries()) {
            for (String m : modes) {
                event.register(themeModel(e.getId(), m));
            }
        }
    }

    /**
     * Forge loads an additional model straight from its id, so it points at models/item/coin_X_mode.json.
     * The same key is used when the model is assigned to the item.
     */
    private static ModelResourceLocation themeModel(ResourceLocation itemId, String mode) {
        ResourceLocation location = ResourceLocation.fromNamespaceAndPath(DecimalCoins.MOD_ID, "item/" + itemId.getPath() + "_" + mode);
        return new ModelResourceLocation(location, "standalone");
    }

    public static void setModelTheme(String mode) {
        if (lastMode.equals(mode)) {
            return;
        }
        lastMode = mode;
        ItemModelShaper itemModelShaper = Minecraft.getInstance().getItemRenderer().getItemModelShaper();
        for (RegistryObject<Item> e : DecimalCoins.ITEMS.getEntries()) {
            if (mode.equals(ServerConfig.BLANK) || mode.equals(ServerConfig.ROMAN)) {
                itemModelShaper.register(e.get(), themeModel(e.getId(), mode));
            } else {
                itemModelShaper.register(e.get(), ModelResourceLocation.inventory(e.getId()));
            }
        }
    }

    static void configLoaded(ModConfigEvent event) {
        if (event.getConfig().getSpec() == ServerConfig.SPEC) {
            setModelTheme(ServerConfig.modeConfig.get());
        }
    }
}
