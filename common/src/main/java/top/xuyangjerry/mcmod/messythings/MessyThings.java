package top.xuyangjerry.mcmod.messythings;

import top.xuyangjerry.mcmod.messythings.init.MessyThingsItems;

public final class MessyThings {
    public static final String MOD_ID = "messythings";

    public static void init() {
        // Write common init code here.
        System.out.println("[Messy Things] Init!");
        MessyThingsItems.register();
    }
}
