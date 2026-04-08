package com.gildedrose.item;

import com.gildedrose.Item;

/** "Conjured" items degrade in quality twice as fast as normal items */
public class ConjuredItem extends GildedItem {

    public ConjuredItem(Item item) {
        super(item);
    }

    @Override
    public void update() {
        decreaseQuality(isExpired() ? 4 : 2);
        decreaseSellIn();
    }
}
