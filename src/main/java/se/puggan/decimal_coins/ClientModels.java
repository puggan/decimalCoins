package se.puggan.decimal_coins;

import net.minecraft.client.renderer.item.properties.select.SelectItemModelProperties;
import net.minecraft.resources.Identifier;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.fml.event.config.ModConfigEvent;

/**
 * Switches the coin item models between the arabic (default), blank and roman variants, per the server config.
 * The item model definitions select on the "decimal_coins:theme" property, which reads {@link #theme}.
 */
@OnlyIn(Dist.CLIENT)
public class ClientModels {
    static volatile String theme = ServerConfig.ARABIC;

    public static void register(BusGroup modBusGroup) {
        // Before the first resource load. Forge has no event for select properties, so this uses the vanilla
        // registry (made public by META-INF/accesstransformer.cfg).
        SelectItemModelProperties.ID_MAPPER.put(Identifier.fromNamespaceAndPath(DecimalCoins.MOD_ID, "theme"), ThemeProperty.TYPE);
        ModConfigEvent.Loading.getBus(modBusGroup).addListener(event -> configChanged(event.getConfig().getSpec()));
        ModConfigEvent.Reloading.getBus(modBusGroup).addListener(event -> configChanged(event.getConfig().getSpec()));
        // Leaving a world: back to the default models
        ModConfigEvent.Unloading.getBus(modBusGroup).addListener(event -> {
            if (event.getConfig().getSpec() == ServerConfig.SPEC) {
                setModelTheme(ServerConfig.ARABIC);
            }
        });
    }

    public static void setModelTheme(String mode) {
        theme = ServerConfig.modes.contains(mode) ? mode : ServerConfig.ARABIC;
    }

    private static void configChanged(Object spec) {
        if (spec == ServerConfig.SPEC) {
            setModelTheme(ServerConfig.modeConfig.get());
        }
    }
}
