package top.xuyangjerry.mcmod.messythings.init;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;

import top.xuyangjerry.mcmod.messythings.MessyThings;
import top.xuyangjerry.mcmod.messythings.item.GasHarpoonItem;

public class MessyThingsItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(MessyThings.MOD_ID, RegistryKeys.ITEM);

    public static final RegistrySupplier<Item> GAS_HARPOON = ITEMS.register("gas_harpoon", GasHarpoonItem::new);

    public static void register() {
        ITEMS.register();
    }
}
