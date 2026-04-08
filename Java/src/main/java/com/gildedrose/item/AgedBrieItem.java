package com.gildedrose.item;

import com.gildedrose.Item;

/** "Aged Brie" increases in quality as it ages */
public class AgedBrieItem extends GildedItem {

    public AgedBrieItem(Item item) {
        super(item);
    }

    @Override
    public void update() {
        increaseQuality(isExpired() ? 2 : 1);
        decreaseSellIn();
    }
}
