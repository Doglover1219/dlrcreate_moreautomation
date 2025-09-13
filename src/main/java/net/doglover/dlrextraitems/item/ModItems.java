package net.doglover.dlrextraitems.item;

import net.doglover.dlrextraitems.DlrExtraItems;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, DlrExtraItems.MOD_ID);

    public static final RegistryObject<Item> DIAMOND_SHEET = ITEMS.register("diamond_sheet",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> EMERALD_DUST = ITEMS.register("emerald_dust",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> LAPIS_LAZULI_DUST = ITEMS.register("lapis_lazuli_dust",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> NETHERITE_SCRAP = ITEMS.register("netherite_scrap",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
