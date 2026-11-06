package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DigitalProductTest {

    private DigitalProduct newEbook() {
        return new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);
    }

    @Test
    void shouldUpdatePriceWhenValid() {
        DigitalProduct ebook = newEbook();
        ebook.setPrice(7.49);
        assertEquals(7.49, ebook.getPrice(), 0.001);
    }

    @Test
    void shouldRejectNegativePrice() {
        DigitalProduct ebook = newEbook();
        assertThrows(IllegalArgumentException.class,
                () -> ebook.setPrice(-0.01));
    }

    @Test
    void shouldDiscountPriceWhenRateIsTenPercent() {
        DigitalProduct ebook = newEbook();
        ebook.applyDiscount(0.10);
        assertEquals(8.991, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldKeepPriceWhenRateIsZero() {
        DigitalProduct ebook = newEbook();
        ebook.applyDiscount(0);
        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldDiscountPriceWhenRateIsTwentyPercent() {
        DigitalProduct ebook = newEbook();
        ebook.applyDiscount(0.20);
        assertEquals(7.992, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldThrowWhenRateIsBelowZero() {
        DigitalProduct ebook = newEbook();
        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(-0.01));
    }

    @Test
    void shouldThrowWhenRateIsAboveTwentyPercent() {
        DigitalProduct ebook = newEbook();
        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(0.21));
    }

    @Test
    void shouldKeepPriceWhenDiscountIsRejected() {
        DigitalProduct ebook = newEbook();
        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(0.21));
        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }
}