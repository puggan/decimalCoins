package se.puggan.decimal_coins;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemModelShaper;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ForgeModelBakery;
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
    static void registerModels(ModelRegistryEvent event) {
        String[] modes = {ServerConfig.BLANK, ServerConfig.ROMAN};
        for (RegistryObject<Item> e : DecimalCoins.ITEMS.getEntries()) {
            for (String m : modes) {
                ResourceLocation location = new ResourceLocation(DecimalCoins.MOD_ID, e.getId().getPath() + "_" + m);
                ForgeModelBakery.addSpecialModel(new ModelResourceLocation(location, "inventory"));
            }
        }
    }

    public static void setModelTheme(String mode) {
        if (lastMode.equals(mode)) {
            return;
        }
        lastMode = mode;
        ItemModelShaper itemModelShaper = Minecraft.getInstance().getItemRenderer().getItemModelShaper();
        for (RegistryObject<Item> e : DecimalCoins.ITEMS.getEntries()) {
            if (mode.equals(ServerConfig.BLANK) || mode.equals(ServerConfig.ROMAN)) {
                ResourceLocation modelLocation = new ResourceLocation(DecimalCoins.MOD_ID, e.getId().getPath() + "_" + mode);
                itemModelShaper.register(e.get(), new ModelResourceLocation(modelLocation, "inventory"));
            } else {
                itemModelShaper.register(e.get(), new ModelResourceLocation(e.getId(), "inventory"));
            }
        }
    }

    static void configLoaded(ModConfigEvent event) {
        if (event.getConfig().getSpec() == ServerConfig.SPEC) {
            setModelTheme(ServerConfig.modeConfig.get());
        }
    }
}
