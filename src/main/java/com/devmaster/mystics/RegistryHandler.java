package com.devmaster.mystics;

import com.devmaster.mystics.blocks.*;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;

import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class RegistryHandler {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, Mystics.MOD_ID);
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Mystics.MOD_ID);
    public static DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Mystics.MOD_ID);
    public static final List<Supplier<? extends ItemLike>> ORIGINAL_ITEMS = new ArrayList<>();

    public static void init() {
        BLOCKS.register(FMLJavaModLoadingContext.get().getModEventBus());
        ITEMS.register(FMLJavaModLoadingContext.get().getModEventBus());
        CREATIVE_TABS.register(FMLJavaModLoadingContext.get().getModEventBus());
    }
    //Blocks
    public static final RegistryObject<Block> WHITE_OAK_WOOD = BLOCKS.register("white_oak_wood", WhiteOakWood::new);
    public static final RegistryObject<Block> WHITE_OAK_LOG = BLOCKS.register("white_oak_log", WhiteOakWood::new);
    public static final RegistryObject<Block> WHITE_OAK_WOOD_FENCE = BLOCKS.register("white_oak_wood_fence", WhiteOakFence::new);
    public static final RegistryObject<Block> WHITE_OAK_WOOD_SLAB = BLOCKS.register("white_oak_wood_slab", WhiteOakSlab::new);
    public static final RegistryObject<Block> WHITE_OAK_WOOD_DOOR = BLOCKS.register("white_oak_wood_door", WhiteOakDoor::new);
    public static final RegistryObject<Block> STRIPPED_WHITE_OAK_LOG = BLOCKS.register("stripped_white_oak_log", WhiteOakWood::new);
    public static final RegistryObject<Block> WHITE_OAK_PLANKS = BLOCKS.register("white_oak_planks", WhiteOakPlanks::new);

    //Block Items
    public static final RegistryObject<Item> WHITE_OAK_WOOD_ITEM = addToTab(ITEMS.register("white_oak_wood", () -> new BlockItemBase(WHITE_OAK_WOOD.get())));
    public static final RegistryObject<Item> WHITE_OAK_LOG_ITEM = addToTab(ITEMS.register("white_oak_log", () -> new BlockItemBase(WHITE_OAK_LOG.get())));
    public static final RegistryObject<Item> WHITE_OAK_WOOD_FENCE_ITEM = addToTab(ITEMS.register("white_oak_wood_fence", () -> new BlockItemBase(WHITE_OAK_WOOD_FENCE.get())));
    public static final RegistryObject<Item> WHITE_OAK_WOOD_SLAB_ITEM = addToTab(ITEMS.register("white_oak_wood_slab", () -> new BlockItemBase(WHITE_OAK_WOOD_SLAB.get())));
    public static final RegistryObject<Item> WHITE_OAK_WOOD_SLAB_DOOR = addToTab(ITEMS.register("white_oak_wood_door", () -> new BlockItemBase(WHITE_OAK_WOOD_DOOR.get())));
    public static final RegistryObject<Item> STRIPPED_WHITE_OAK_LOG_ITEM = addToTab(ITEMS.register("stripped_white_oak_log",() -> new BlockItemBase(STRIPPED_WHITE_OAK_LOG.get())));
    public static final RegistryObject<Item> WHITE_OAK_WOOD_PLANKS = addToTab(ITEMS.register("white_oak_planks", () -> new BlockItemBase(WHITE_OAK_PLANKS.get())));

    public static final RegistryObject<CreativeModeTab> TAB = CREATIVE_TABS.register("originals", () -> CreativeModeTab.builder()
            .icon(() -> {
                return new ItemStack(RegistryHandler.WHITE_OAK_WOOD.get());
            })
            .title(Component.translatable("itemGroup.originals"))
            .displayItems((type, output) -> {
                ORIGINAL_ITEMS.forEach(itemLike -> output.accept(itemLike.get()));
            })
            .build());

    public static <I extends Item> RegistryObject<I> addToTab(RegistryObject<I> itemLike) {
        ORIGINAL_ITEMS.add(itemLike);
        return itemLike;
    }
}
