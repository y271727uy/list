package com.list.loot;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParam;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * Checks the biome at the loot origin (the bobber when fishing).
 * Each entry is a biome id or a biome tag prefixed with '#'.
 * any_of: at least one must match (empty = no restriction); all_of: every one must match; none_of: none may match.
 */
public final class BiomeCheckCondition implements LootItemCondition {
    private final List<String> anyOf;
    private final List<String> allOf;
    private final List<String> noneOf;

    public BiomeCheckCondition(List<String> anyOf, List<String> allOf, List<String> noneOf) {
        this.anyOf = List.copyOf(anyOf);
        this.allOf = List.copyOf(allOf);
        this.noneOf = List.copyOf(noneOf);
    }

    @Override
    public LootItemConditionType getType() {
        return ModLoot.BIOME_CHECK.get();
    }

    @Override
    public Set<LootContextParam<?>> getReferencedContextParams() {
        return Set.of(LootContextParams.ORIGIN);
    }

    @Override
    public boolean test(LootContext context) {
        Vec3 origin = context.getParamOrNull(LootContextParams.ORIGIN);
        if (origin == null) {
            return false;
        }
        Holder<Biome> biome = context.getLevel().getBiome(BlockPos.containing(origin));
        if (!anyOf.isEmpty() && anyOf.stream().noneMatch(entry -> matches(biome, entry))) {
            return false;
        }
        if (!allOf.stream().allMatch(entry -> matches(biome, entry))) {
            return false;
        }
        return noneOf.stream().noneMatch(entry -> matches(biome, entry));
    }

    private static boolean matches(Holder<Biome> biome, String entry) {
        if (entry.startsWith("#")) {
            return biome.is(TagKey.create(Registries.BIOME, new ResourceLocation(entry.substring(1))));
        }
        return biome.is(ResourceKey.create(Registries.BIOME, new ResourceLocation(entry)));
    }

    public static final class Serializer implements net.minecraft.world.level.storage.loot.Serializer<BiomeCheckCondition> {
        @Override
        public void serialize(JsonObject json, BiomeCheckCondition condition, JsonSerializationContext context) {
            write(json, "any_of", condition.anyOf);
            write(json, "all_of", condition.allOf);
            write(json, "none_of", condition.noneOf);
        }

        @Override
        public BiomeCheckCondition deserialize(JsonObject json, JsonDeserializationContext context) {
            return new BiomeCheckCondition(read(json, "any_of"), read(json, "all_of"), read(json, "none_of"));
        }

        private static void write(JsonObject json, String key, List<String> values) {
            if (!values.isEmpty()) {
                JsonArray array = new JsonArray();
                values.forEach(array::add);
                json.add(key, array);
            }
        }

        private static List<String> read(JsonObject json, String key) {
            List<String> values = new ArrayList<>();
            if (json.has(key)) {
                GsonHelper.getAsJsonArray(json, key).forEach(element -> values.add(element.getAsString()));
            }
            return values;
        }
    }
}
