package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    @Test
    void foo() {
        Item[] items = new Item[] { new Item("foo", 0, 0) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals("foo", app.items[0].name);
    }

    @Test
    void testBackstage(){
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 11, 20)};
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        app.updateQuality();
        app.updateQuality();
    }
    @Test
    void testNormalObjectLosesOneQualityByDay(){
        Item[] items = new Item[] { new Item("Elixir of the Mongoose", 10, 20)};

        GildedRose app = new GildedRose(items);
        app.updateQuality();

        assertThat(app.items[0].sellIn).isEqualTo(9);
        assertThat(app.items[0].quality).isEqualTo(19);
    }


    @Test
    void testNormalObjectLosesQualityTwiceAsFastAfterDate(){
        Item[] items = new Item[] { new Item("Elixir of the Mongoose", 0, 20)};

        GildedRose app = new GildedRose(items);
        app.updateQuality();

        assertThat(app.items[0].sellIn).isEqualTo(-1);
        assertThat(app.items[0].quality).isEqualTo(18);
    }

    @Test
    void testNormalObjectNeverHasNegativeQuality(){
        Item[] items = new Item[] { new Item("Elixir of the Mongoose", 0, 1)};

        GildedRose app = new GildedRose(items);
        app.updateQuality();

        assertThat(app.items[0].sellIn).isEqualTo(-1);
        assertThat(app.items[0].quality).isEqualTo(0);
    }

    @Test
    void testAgedBrieObjectIncreasesQualityByOne(){
        Item[] items = new Item[] { new Item("Aged Brie", 21, 1)};

        GildedRose app = new GildedRose(items);
        app.updateQuality();

        assertThat(app.items[0].quality).isEqualTo(2);
    }

    @Test
    void testQualityOfAnObjectNeverExceedsFifty(){
        Item[] items = new Item[] { new Item("Aged Brie", 21, 50)};

        GildedRose app = new GildedRose(items);
        app.updateQuality();

        assertThat(app.items[0].quality).isEqualTo(50);
    }

    @Test
    void testSulfurasObjectDoesNotChange(){
        Item[] items = new Item[] { new Item("Sulfuras, Hand of Ragnaros", 15, 80)};

        GildedRose app = new GildedRose(items);
        app.updateQuality();

        assertThat(app.items[0].sellIn).isEqualTo(15);
        assertThat(app.items[0].quality).isEqualTo(80);
    }

    @Test
    void testBackstageObjectIncreaseByOneIfSellInGreaterThanTen(){
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 15, 20)};

        GildedRose app = new GildedRose(items);
        app.updateQuality();

        assertThat(app.items[0].quality).isEqualTo(21);
    }

    @Test
    void testBackstageObjectIncreaseByTwoIfSellInFromTenToSix(){
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 9, 20)};

        GildedRose app = new GildedRose(items);
        app.updateQuality();

        assertThat(app.items[0].quality).isEqualTo(22);
    }

    @Test
    void testBackstageObjectIncreaseByThreeIfSellInFromFiveToOne(){
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 2, 20)};

        GildedRose app = new GildedRose(items);
        app.updateQuality();

        assertThat(app.items[0].quality).isEqualTo(23);
    }

    @Test
    void testBackstageObjectQualityDropToZeroAfterConcert(){
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 0, 20)};

        GildedRose app = new GildedRose(items);
        app.updateQuality();

        assertThat(app.items[0].quality).isEqualTo(0);
    }

    @Test
    void testBackstageObjectIncreasesByOneWhenSellInIsEleven(){
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 11, 20)};

        GildedRose app = new GildedRose(items);
        app.updateQuality();

        assertThat(app.items[0].quality).isEqualTo(21);
    }

    @Test
    void testBackstageObjectIncreasesByTwoWhenSellInIsTen(){
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 10, 20)};

        GildedRose app = new GildedRose(items);
        app.updateQuality();

        assertThat(app.items[0].quality).isEqualTo(22);
    }

    @Test
    void testBackstageObjectIncreasesByTwoWhenSellInIsSix(){
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 6, 20)};

        GildedRose app = new GildedRose(items);
        app.updateQuality();

        assertThat(app.items[0].quality).isEqualTo(22);
    }

    @Test
    void testBackstageObjectIncreasesByThreeWhenSellInIsFive(){
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 5, 20)};

        GildedRose app = new GildedRose(items);
        app.updateQuality();

        assertThat(app.items[0].quality).isEqualTo(23);
    }

    @Test
    void testBackstageObjectIncreasesByThreeWhenSellInIsOne(){
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 1, 20)};

        GildedRose app = new GildedRose(items);
        app.updateQuality();

        assertThat(app.items[0].quality).isEqualTo(23);
    }

}
