package com.gildedrose.item;

import com.gildedrose.Item;

/** "Backstage passes" increase in quality as sellIn approaches, drops to 0 after the concert */
public class BackstagePassItem extends GildedItem {

    public BackstagePassItem(Item item) {
        super(item);
    }

    @Override
    public void update() {
        if (isExpired()) {
            item.setQuality(0);
        } else if (item.getSellIn() <= 5) {
            increaseQuality(3);
        } else if (item.getSellIn() <= 10) {
            increaseQuality(2);
        } else {
            increaseQuality(1);
        }
        decreaseSellIn();
    }
}
