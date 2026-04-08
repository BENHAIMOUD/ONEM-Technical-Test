package com.gildedrose.item;

import com.gildedrose.Item;

/**
 * Abstract base class for all items in the Gilded Rose system.
 * Provides common functionality for updating quality and sellIn.
 */
public abstract class GildedItem {

    protected static final int MAX_QUALITY = 50;
    protected static final int MIN_QUALITY = 0;

    protected final Item item;

    protected GildedItem(Item item) {
        this.item = item;
    }

    /** Updates the item quality and sellIn according to its rules */
    public abstract void update();

    /** Increases item quality by a given amount, respecting MAX_QUALITY */
    protected void increaseQuality(int amount) {
        item.setQuality(Math.min(MAX_QUALITY, item.getQuality() + amount));
    }

    /** Decreases item quality by a given amount, respecting MIN_QUALITY */
    protected void decreaseQuality(int amount) {
        item.setQuality(Math.max(MIN_QUALITY, item.getQuality() - amount));
    }

    /** Decreases the sellIn value by 1 */
    protected void decreaseSellIn() {
        item.setSellIn(item.getSellIn() - 1);
    }

    /** Checks if the item is past its sell-by date */
    protected boolean isExpired() {
        return item.getSellIn() <= 0;
    }

    /** Returns the current quality of the item */
    public int getQuality() {
        return item.getQuality();
    }

    /** Returns the current sellIn of the item */
    public int getSellIn() {
        return item.getSellIn();
    }

    /** Returns the name of the item */
    public String getName() {
        return item.getName();
    }
}
