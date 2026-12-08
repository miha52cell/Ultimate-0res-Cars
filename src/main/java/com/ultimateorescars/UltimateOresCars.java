package com.ultimateorescars;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.MinecartItem;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(UltimateOresCars.MODID)
public class UltimateOresCars {
    public static final String MODID = "ultimateorescars";
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final RegistryObject<Block> RUBY_ORE = ore("ruby_ore", MapColor.COLOR_RED, 3.5f);
    public static final RegistryObject<Block> SAPPHIRE_ORE = ore("sapphire_ore", MapColor.COLOR_BLUE, 3.5f);
    public static final RegistryObject<Block> TITANIUM_ORE = ore("titanium_ore", MapColor.METAL, 4.0f);
    public static final RegistryObject<Block> URANIUM_ORE = ore("uranium_ore", MapColor.COLOR_GREEN, 4.0f);
    public static final RegistryObject<Block> COSMIC_ORE = ore("cosmic_ore", MapColor.COLOR_PURPLE, 5.0f);
    public static final RegistryObject<Block> RAINBOW_ORE = ore("rainbow_ore", MapColor.COLOR_MAGENTA, 5.0f);

    public static final RegistryObject<Item> RUBY = item("ruby");
    public static final RegistryObject<Item> SAPPHIRE = item("sapphire");
    public static final RegistryObject<Item> TITANIUM_INGOT = item("titanium_ingot");
    public static final RegistryObject<Item> URANIUM_INGOT = item("uranium_ingot");
    public static final RegistryObject<Item> COSMIC_INGOT = item("cosmic_ingot");
    public static final RegistryObject<Item> RAINBOW_INGOT = item("rainbow_ingot");
    public static final RegistryObject<Item> TITANIUM_DRILL = item("titanium_drill");
    public static final RegistryObject<Item> COSMIC_PICKAXE = item("cosmic_pickaxe");
    public static final RegistryObject<Item> TITANIUM_HELMET = item("titanium_helmet");
    public static final RegistryObject<Item> TITANIUM_CHESTPLATE = item("titanium_chestplate");
    public static final RegistryObject<Item> TITANIUM_LEGGINGS = item("titanium_leggings");
    public static final RegistryObject<Item> TITANIUM_BOOTS = item("titanium_boots");
    public static final RegistryObject<Item> FUEL_CAN = item("fuel_can");
    public static final RegistryObject<Item> ENGINE = item("engine");
    public static final RegistryObject<Item> WHEEL = item("wheel");
    public static final RegistryObject<Item> CAR_CHASSIS = item("car_chassis");
    public static final RegistryObject<Item> GARAGE_TOOL = item("garage_tool");
    public static final RegistryObject<Item> SPORTS_CAR = ITEMS.register("sports_car", () -> new MinecartItem(AbstractMinecart.Type.RIDEABLE, new Item.Properties()));
    public static final RegistryObject<Item> OFFROAD_CAR = ITEMS.register("offroad_car", () -> new MinecartItem(AbstractMinecart.Type.RIDEABLE, new Item.Properties()));

    public static final RegistryObject<CreativeModeTab> TAB = TABS.register("main", () -> CreativeModeTab.builder()
        .title(Component.translatable("itemGroup.ultimateorescars"))
        .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
        .icon(() -> TITANIUM_INGOT.get().getDefaultInstance())
        .displayItems((params, output) -> {
            BLOCKS.getEntries().forEach(block -> output.accept(block.get()));
            ITEMS.getEntries().forEach(item -> output.accept(item.get()));
        }).build());

    public UltimateOresCars(FMLJavaModLoadingContext context) {
        IEventBus bus = context.getModEventBus();
        BLOCKS.register(bus); ITEMS.register(bus); TABS.register(bus);
    }

    private static RegistryObject<Block> ore(String name, MapColor color, float strength) {
        RegistryObject<Block> block = BLOCKS.register(name, () -> new Block(BlockBehaviour.Properties.of().mapColor(color).strength(strength).requiresCorrectToolForDrops()));
        ITEMS.register(name, () -> new net.minecraft.world.item.BlockItem(block.get(), new Item.Properties()));
        return block;
    }
    private static RegistryObject<Item> item(String name) { return ITEMS.register(name, () -> new Item(new Item.Properties())); }
}
