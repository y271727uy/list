package com.list.loot;

import com.list.ListMod;
import com.mojang.serialization.Codec;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModLoot {
    private static final DeferredRegister<LootItemConditionType> CONDITIONS =
            DeferredRegister.create(Registries.LOOT_CONDITION_TYPE, ListMod.MODID);
    private static final DeferredRegister<Codec<? extends IGlobalLootModifier>> MODIFIERS =
            DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, ListMod.MODID);

    public static final RegistryObject<LootItemConditionType> BIOME_CHECK =
            CONDITIONS.register("biome_check", () -> new LootItemConditionType(new BiomeCheckCondition.Serializer()));
    public static final RegistryObject<Codec<FishingCatchModifier>> FISHING_CATCH =
            MODIFIERS.register("fishing_catch", FishingCatchModifier.CODEC);

    private ModLoot() {
    }

    public static void register(IEventBus bus) {
        CONDITIONS.register(bus);
        MODIFIERS.register(bus);
    }
}
