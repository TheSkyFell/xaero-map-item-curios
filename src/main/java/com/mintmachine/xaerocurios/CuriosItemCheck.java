package com.mintmachine.xaerocurios;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import top.theillusivec4.curios.api.CuriosApi;

/** Whether a player has an item in any of their Curios slots. */
public final class CuriosItemCheck {
    private static final Logger LOG = LoggerFactory.getLogger(XaeroMapItemCurios.MOD_ID);

    /** Set after the first failure; from then on Curios is left alone for the rest of the session. */
    private static boolean failed;

    private CuriosItemCheck() {}

    public static boolean isWorn(Player player, Item item) {
        if (player == null || item == null || item == Items.AIR || failed) {
            return false;
        }
        try {
            return CuriosApi.getCuriosInventory(player).map(handler -> handler.isEquipped(item)).orElse(false);
        } catch (RuntimeException | LinkageError e) {
            // Never break the map over this
            failed = true;
            LOG.error("Couldn't read Curios slots; the map item now only counts from the hotbar, off hand and "
                    + "armour", e);
            return false;
        }
    }
}
