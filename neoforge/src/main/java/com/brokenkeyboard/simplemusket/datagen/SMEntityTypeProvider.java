package com.brokenkeyboard.simplemusket.datagen;

import com.brokenkeyboard.simplemusket.Constants;
import com.brokenkeyboard.simplemusket.ModRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityType;

import java.util.concurrent.CompletableFuture;

public class SMEntityTypeProvider extends EntityTypeTagsProvider {

    private static final ResourceKey<EntityType<?>> GUNSLINGER = ResourceKey.create(Registries.ENTITY_TYPE, ModRegistry.location("gunslinger"));

    public SMEntityTypeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, Constants.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        this.tag(EntityTypeTags.ILLAGER).add(GUNSLINGER);
        this.tag(EntityTypeTags.RAIDERS).add(GUNSLINGER);
        this.tag(EntityTypeTags.ILLAGER_FRIENDS).add(GUNSLINGER);
        this.tag(EntityTypeTags.IMPACT_PROJECTILES).add(ResourceKey.create(Registries.ENTITY_TYPE, ModRegistry.location("bullet")));
    }
}
