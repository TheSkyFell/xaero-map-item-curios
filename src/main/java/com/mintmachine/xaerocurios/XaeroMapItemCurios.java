package com.mintmachine.xaerocurios;

import net.neoforged.fml.common.Mod;

/**
 * Xaero's Minimap and Xaero's World Map can require an item before they work ({@code minimap_item} and
 * {@code map_item} in their config profiles). They only look for it in the hotbar, the off hand and the armour
 * slots. This mod's mixins make an item worn in any Accessories slot count too (Curios slots included, through the
 * Accessories Compatibility Layer). Nothing else is changed, so with no item configured (Xaero's default) the maps
 * work as before.
 */
@Mod(XaeroMapItemCurios.MOD_ID)
public final class XaeroMapItemCurios {
    public static final String MOD_ID = "xaero_map_item_curios";
}
