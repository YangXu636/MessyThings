package top.xuyangjerry.mcmod.messythings.item;

import net.minecraft.item.Item;
import net.minecraft.item.TridentItem;
import net.minecraft.util.Rarity;

public class GasHarpoonItem extends Item {
    public GasHarpoonItem() {
        super(new Item.Settings().rarity(Rarity.RARE).maxDamage(250));
    }
}
