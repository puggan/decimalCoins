package se.puggan.decimal_coins;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemModelShaper;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

/**
 * Switches the coin item models between the arabic (default), blank and roman variants, per the server config.
 */
@OnlyIn(Dist.CLIENT)
public class ClientModels {
    private static String lastMode = ServerConfig.ARABIC;

    public static void register(IEventBus modEventBus) {
        modEventBus.addListener(ClientModels::registerModels);
        modEventBus.addListener(ClientModels::configLoaded);
        modEventBus.addListener(ClientModels::configReloaded);
        modEventBus.addListener(ClientModels::configUnloaded);
    }

    /** The blank and roman models are not referenced by any item, so they must be loaded explicitly. */
    static void registerModels(ModelEvent.RegisterAdditional event) {
        String[] modes = {ServerConfig.BLANK, ServerConfig.ROMAN};
        for (DeferredHolder<Item, ? extends Item> e : DecimalCoins.ITEMS.getEntries()) {
            for (String m : modes) {
                ResourceLocation location = new ResourceLocation(DecimalCoins.MOD_ID, e.getId().getPath() + "_" + m);
                event.register(new ModelResourceLocation(location, "inventory"));
            }
        }
    }

    public static void setModelTheme(String mode) {
        if (lastMode.equals(mode)) {
            return;
        }
        lastMode = mode;
        ItemModelShaper itemModelShaper = Minecraft.getInstance().getItemRenderer().getItemModelShaper();
        for (DeferredHolder<Item, ? extends Item> e : DecimalCoins.ITEMS.getEntries()) {
            if (mode.equals(ServerConfig.BLANK) || mode.equals(ServerConfig.ROMAN)) {
                ResourceLocation modelLocation = new ResourceLocation(DecimalCoins.MOD_ID, e.getId().getPath() + "_" + mode);
                itemModelShaper.register(e.get(), new ModelResourceLocation(modelLocation, "inventory"));
            } else {
                itemModelShaper.register(e.get(), new ModelResourceLocation(e.getId(), "inventory"));
            }
        }
    }

    static void configLoaded(ModConfigEvent.Loading event) {
        if (event.getConfig().getSpec() == ServerConfig.SPEC) {
            setModelTheme(ServerConfig.modeConfig.get());
        }
    }

    static void configReloaded(ModConfigEvent.Reloading event) {
        if (event.getConfig().getSpec() == ServerConfig.SPEC) {
            setModelTheme(ServerConfig.modeConfig.get());
        }
    }

    /** Leaving a world: back to the default models. The config can't be read while it unloads. */
    static void configUnloaded(ModConfigEvent.Unloading event) {
        if (event.getConfig().getSpec() == ServerConfig.SPEC) {
            setModelTheme(ServerConfig.ARABIC);
        }
    }
}
