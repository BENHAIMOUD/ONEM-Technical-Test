package com.gildedrose.item;

import com.gildedrose.Item;

/** "Sulfuras" is legendary; neither quality nor sellIn change */
public class SulfurasItem extends GildedItem {

    public SulfurasItem(Item item) {
        super(item);
    }

    @Override
    public void update() {
        // Legendary item: nothing changes
    }
}
