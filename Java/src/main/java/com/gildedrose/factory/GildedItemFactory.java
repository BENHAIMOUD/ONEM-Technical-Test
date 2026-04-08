package com.gildedrose.factory;

import com.gildedrose.Item;
import com.gildedrose.item.*;

/**
 * Factory class to create GildedItem instances based on the Item's name.
 * This allows polymorphic behavior for different types of items.
 */
public final class GildedItemFactory {

    private GildedItemFactory() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static final String AGED_BRIE = "Aged Brie";
    public static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    public static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    public static final String CONJURED = "Conjured Mana Cake";
    public  static GildedItem create(Item item) {
        return switch (item.getName()) {
            case AGED_BRIE -> new AgedBrieItem(item);
            case BACKSTAGE_PASS -> new BackstagePassItem(item);
            case SULFURAS -> new SulfurasItem(item);
            case CONJURED -> new ConjuredItem(item);
            default -> new NormalItem(item);
        };
    }

}
