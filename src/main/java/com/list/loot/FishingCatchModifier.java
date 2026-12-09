package com.list.loot;

import com.google.common.base.Suppliers;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;

import javax.annotation.Nonnull;
import java.util.function.Supplier;

/**
 * Swaps one caught fish for a roll from {@code loot_table}, leaving junk and treasure alone.
 * The fishing tables themselves are never replaced; if the roll yields nothing the original catch stays.
 */
public final class FishingCatchModifier extends LootModifier {
    public static final Supplier<Codec<FishingCatchModifier>> CODEC = Suppliers.memoize(() ->
            RecordCodecBuilder.create(instance -> codecStart(instance)
                    .and(ResourceLocation.CODEC.fieldOf("loot_table").forGetter(modifier -> modifier.lootTable))
                    .and(TagKey.codec(Registries.ITEM).fieldOf("replaceable").forGetter(modifier -> modifier.replaceable))
                    .apply(instance, FishingCatchModifier::new)));

    private final ResourceLocation lootTable;
    private final TagKey<Item> replaceable;

    public FishingCatchModifier(LootItemCondition[] conditions, ResourceLocation lootTable, TagKey<Item> replaceable) {
        super(conditions);
        this.lootTable = lootTable;
        this.replaceable = replaceable;
    }

    @Nonnull
    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        for (int i = 0; i < generatedLoot.size(); i++) {
            if (generatedLoot.get(i).is(replaceable)) {
                LootTable table = context.getResolver().getLootTable(lootTable);
                ObjectArrayList<ItemStack> rolled = new ObjectArrayList<>();
                table.getRandomItemsRaw(context, rolled::add);
                if (!rolled.isEmpty()) {
                    generatedLoot.set(i, rolled.get(0));
                }
                break;
            }
        }
        return generatedLoot;
    }

    @Override
    public Codec<? extends IGlobalLootModifier> codec() {
        return CODEC.get();
    }
}
