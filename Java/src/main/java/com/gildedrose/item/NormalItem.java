package com.gildedrose.item;

import com.gildedrose.Item;

/** Normal items degrade in quality by 1 per day, 2 after expiration */
public class NormalItem extends GildedItem {

    public NormalItem(Item item) {
        super(item);
    }

    @Override
    public void update() {
        decreaseQuality(isExpired() ? 2 : 1);
        decreaseSellIn();
    }
}
