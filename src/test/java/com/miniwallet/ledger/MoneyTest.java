package com.miniwallet.ledger;

import org.junit.jupiter.api.Test;

import java.util.Currency;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MoneyTest {

    @Test
    void equalsIgnoresTrailingZeros() {
        Money a = Money.of("2.0", "USD");
        Money b = Money.of("2.00", "USD");

        assertEquals(a, b);
    }

    @Test
    void addSameCurrency() {
        Money sum = Money.of("10.50", "USD").add(Money.of("2.25", "USD"));

        assertEquals(Money.of("12.75", "USD"), sum);
    }

    @Test
    void addDifferentCurrencyThrows() {
        Money usd = Money.of("1", "USD");
        Money vnd = Money.of("1", "VND");

        assertThrows(IllegalArgumentException.class, () -> usd.add(vnd));
    }

    @Test
    void subtractCanBeNegative() {
        Money result = Money.of("5.00", "USD").subtract(Money.of("7.00", "USD"));

        assertTrue(result.isNegative());
        assertEquals(Money.of("-2.00", "USD"), result);
    }

    @Test
    void roundsHalfUp() {
        assertEquals(Money.of("1.01", "USD"), Money.of("1.005", "USD"));
    }

    @Test
    void nullAmountThrows() {
        Currency usd = Currency.getInstance("USD");

        assertThrows(IllegalArgumentException.class, () -> new Money(null, usd));
    }

    @Test
    void addNormalizesScale() {
        Money sum = Money.of("10.5", "USD").add(Money.of("2.5", "USD"));

        assertEquals(Money.of("13.00", "USD"), sum);
    }
}