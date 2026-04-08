package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertAll;

class GildedRoseTest {

    // Helper method to create a GildedRose instance with a single item
    private GildedRose createGildedRose(String name, int sellIn, int quality) {
        return new GildedRose(new Item[]{ new Item(name, sellIn, quality) });
    }

    // Aged Brie Tests
    @Test
    void agedBrieShouldIncreaseQuality() {
        GildedRose app = createGildedRose("Aged Brie", 2, 0);

        app.updateQuality();

        assertAll(
            () -> assertEquals(1, app.items[0].getQuality()),
            () -> assertEquals(1, app.items[0].getSellIn())
        );
    }

    @Test
    void agedBrieQualityShouldNotExceed50() {
        GildedRose app = createGildedRose("Aged Brie", 2, 50);

        app.updateQuality();

        assertEquals(50, app.items[0].getQuality());
    }

    // Sulfuras Tests

    @Test
    void sulfurasShouldNeverChangeQualityOrSellIn() {
        GildedRose app = createGildedRose("Sulfuras, Hand of Ragnaros", 0, 80);

        app.updateQuality();

        assertAll(
            () -> assertEquals(80, app.items[0].getQuality()),
            () -> assertEquals(0, app.items[0].getSellIn())
        );
    }

    // Backstage Passes Tests

    @Test
    void backstagePassesShouldIncreaseQualityBy2WhenSellInIs10OrLess() {
        GildedRose app = createGildedRose("Backstage passes to a TAFKAL80ETC concert", 10, 20);

        app.updateQuality();

        assertAll(
            () -> assertEquals(22, app.items[0].getQuality()),
            () -> assertEquals(9, app.items[0].getSellIn())
        );
    }

    @Test
    void backstagePassesShouldIncreaseQualityBy3WhenSellInIs5OrLess() {
        GildedRose app = createGildedRose("Backstage passes to a TAFKAL80ETC concert", 5, 20);

        app.updateQuality();

        assertAll(
            () -> assertEquals(23, app.items[0].getQuality()),
            () -> assertEquals(4, app.items[0].getSellIn())
        );
    }

    @Test
    void backstagePassesShouldDropToZeroQualityAfterConcert() {
        GildedRose app = createGildedRose("Backstage passes to a TAFKAL80ETC concert", 0, 20);

        app.updateQuality();

        assertEquals(0, app.items[0].getQuality());
    }

    // Conjured Items Tests

    @Test
    void conjuredItemsShouldDegradeTwiceAsFast() {
        GildedRose app = createGildedRose("Conjured Mana Cake", 3, 6);

        app.updateQuality();

        assertAll(
            () -> assertEquals(4, app.items[0].getQuality()),
            () -> assertEquals(2, app.items[0].getSellIn())
        );
    }

    @Test
    void conjuredItemsQualityShouldNotGoNegative() {
        GildedRose app = createGildedRose("Conjured Mana Cake", 1, 1);

        app.updateQuality();

        assertEquals(0, app.items[0].getQuality());
    }

    @Test
    void conjuredItemsDegradeTwiceAsFastAfterExpiration() {
        GildedRose app = createGildedRose("Conjured Mana Cake", 0, 6);
        app.updateQuality();
        assertEquals(2, app.items[0].getQuality());
    }
    // Normal Item Tests

    @Test
    void normalItemShouldDecreaseQualityAndSellInByOne() {
        GildedRose app = createGildedRose("Normal Item", 5, 10);

        app.updateQuality();

        assertAll(
            () -> assertEquals(9, app.items[0].getQuality()),
            () -> assertEquals(4, app.items[0].getSellIn())
        );
    }

    @Test
    void normalItemQualityShouldNotGoNegative() {
        GildedRose app = createGildedRose("Normal Item", 5, 0);

        app.updateQuality();

        assertEquals(0, app.items[0].getQuality());
    }
}
