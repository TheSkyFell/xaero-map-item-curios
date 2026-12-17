package com.mintmachine.xaerocurios;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import io.wispforest.accessories.api.AccessoriesCapability;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

/**
 * Whether a player wears an item in any of their Accessories slots. With the Accessories Compatibility Layer, Curios
 * slots are Accessories slots too, so they count as well.
 */
public final class AccessoriesItemCheck {
    private static final Logger LOG = LoggerFactory.getLogger(XaeroMapItemCurios.MOD_ID);

    /** Set after the first failure; from then on Accessories is left alone for the rest of the session. */
    private static boolean failed;

    private AccessoriesItemCheck() {}

    public static boolean isWorn(Player player, Item item) {
        if (player == null || item == null || item == Items.AIR || failed) {
            return false;
        }
        try {
            AccessoriesCapability capability = AccessoriesCapability.get(player);
            return capability != null && capability.isEquipped(item);
        } catch (RuntimeException | LinkageError e) {
            // Never break the map over this
            failed = true;
            LOG.error("Couldn't read Accessories slots; the map item now only counts from the hotbar, off hand and "
                    + "armour", e);
            return false;
        }
    }
}
