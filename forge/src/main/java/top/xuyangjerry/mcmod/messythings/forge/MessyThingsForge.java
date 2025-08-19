package top.xuyangjerry.mcmod.messythings.forge;

import dev.architectury.platform.forge.EventBuses;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import top.xuyangjerry.mcmod.messythings.MessyThings;

@Mod(MessyThings.MOD_ID)
public final class MessyThingsForge {
    public MessyThingsForge() {
        // Submit our event bus to let Architectury API register our content on the right time.
        //noinspection removal
        EventBuses.registerModEventBus(MessyThings.MOD_ID, FMLJavaModLoadingContext.get().getModEventBus());

        // Run our common setup.
        MessyThings.init();
    }
}
