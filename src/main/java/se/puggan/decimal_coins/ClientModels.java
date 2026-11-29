package se.puggan.decimal_coins;

import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.client.event.RegisterSelectItemModelPropertyEvent;

/**
 * Switches the coin item models between the arabic (default), blank and roman variants, per the server config.
 * The item model definitions select on the "decimal_coins:theme" property, which reads {@link #theme}.
 */
@OnlyIn(Dist.CLIENT)
public class ClientModels {
    static volatile String theme = ServerConfig.ARABIC;

    public static void register(IEventBus modEventBus) {
        modEventBus.addListener(ClientModels::registerProperties);
        modEventBus.addListener(ClientModels::configLoaded);
        modEventBus.addListener(ClientModels::configReloaded);
        modEventBus.addListener(ClientModels::configUnloaded);
    }

    static void registerProperties(RegisterSelectItemModelPropertyEvent event) {
        event.register(Identifier.fromNamespaceAndPath(DecimalCoins.MOD_ID, "theme"), ThemeProperty.TYPE);
    }

    public static void setModelTheme(String mode) {
        theme = ServerConfig.modes.contains(mode) ? mode : ServerConfig.ARABIC;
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

    /** Leaving a world: back to the default models. */
    static void configUnloaded(ModConfigEvent.Unloading event) {
        if (event.getConfig().getSpec() == ServerConfig.SPEC) {
            setModelTheme(ServerConfig.ARABIC);
        }
    }
}
