package com.brokenkeyboard.simplemusket.datagen;

import com.brokenkeyboard.simplemusket.ModRegistry;
import com.brokenkeyboard.simplemusket.SimpleMusket;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.stream.Stream;

public class SMLootProvider extends EntityLootSubProvider {

    protected final HolderGetter<Enchantment> enchantments;

    public SMLootProvider(LootTableSubProvider.Context context) {
        super(FeatureFlags.DEFAULT_FLAGS, context);
        enchantments = context.lookup(Registries.ENCHANTMENT);
    }

    @Override
    protected Stream<EntityType<?>> getKnownEntityTypes() {
        return SimpleMusket.ENTITIES.getEntries()
                .stream().map(Holder::value)
                .filter(entityType -> entityType.getCategory() != MobCategory.MISC)
                .map(entityType -> (EntityType<?>) entityType);
    }

    @Override
    public void generate() {
        this.add(ModRegistry.GUNSLINGER.value(),
                LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1))
                        .add(LootItem.lootTableItem(ModRegistry.CARTRIDGE.value())
                                .apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 4)))
                                .apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.enchantments, ContextFloatProviders.between(0, 1))))));
    }
}
