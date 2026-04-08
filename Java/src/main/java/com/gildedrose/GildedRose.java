package com.gildedrose;
import com.gildedrose.factory.GildedItemFactory;
import com.gildedrose.item.GildedItem;

/**
 * GildedRose system which manages daily updates for a list of items.
 */
class GildedRose {
    protected final GildedItem[] items;

    /**
     * Constructs the GildedRose system with the given items.
     *
     * @param items array of items from inventory
     */
    public GildedRose(Item[] items) {
        this.items = new GildedItem[items.length];
        for (int i = 0; i < items.length; i++) {
            this.items[i] = GildedItemFactory.create(items[i]);
        }
    }

    /** Updates the quality of all items for one day */
    public void updateQuality() {
        for (GildedItem item : items) {
            item.update();
        }
    }

}
