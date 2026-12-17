package io.wispforest.accessories.api;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;

/** Stub of Accessories 1.1.0-beta.54+1.21.1 (only what this mod calls). */
public interface AccessoriesCapability {
    static AccessoriesCapability get(LivingEntity livingEntity) {
        throw new AssertionError("stub");
    }

    default boolean isEquipped(Item item) {
        throw new AssertionError("stub");
    }
}
