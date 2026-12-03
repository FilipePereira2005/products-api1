package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DigitalProductTest {

    private DigitalProduct ebook() {
        return new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);
    }

    @Test
    void shouldUpdatePriceWhenValid() {
        // Arrange
        DigitalProduct ebook = ebook();

        // Act
        ebook.setPrice(7.49);

        // Assert
        assertEquals(7.49, ebook.getPrice(), 0.001);
    }

    @Test
    void shouldRejectNegativePrice() {
        DigitalProduct ebook = ebook();

        assertThrows(IllegalArgumentException.class,
                () -> ebook.setPrice(-0.01));
    }

    @Test
    void shouldApplyOrdinaryDiscount() {
        DigitalProduct ebook = ebook();

        ebook.applyDiscount(0.10);

        assertEquals(8.991, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldAcceptZeroDiscount() {
        DigitalProduct ebook = ebook();

        ebook.applyDiscount(0);

        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldAcceptMaximumDiscount() {
        DigitalProduct ebook = ebook();

        ebook.applyDiscount(0.20);

        assertEquals(7.992, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldRejectNegativeDiscount() {
        DigitalProduct ebook = ebook();

        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(-0.01));
    }

    @Test
    void shouldRejectDiscountAboveMaximum() {
        DigitalProduct ebook = ebook();

        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(0.21));
    }

    @Test
    void shouldKeepOriginalPriceAfterRejectedDiscount() {
        DigitalProduct ebook = ebook();

        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(0.21));

        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }
}
