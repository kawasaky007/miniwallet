package com.miniwallet.ledger;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;

public record Money(BigDecimal amount, Currency currency) {
    public Money {

        if (amount == null || currency == null) {
            throw new IllegalArgumentException("amount và currency không được null ");
        }
        amount = amount.setScale(currency.getDefaultFractionDigits(), RoundingMode.HALF_UP);
    }

    public static Money of(String amount, String currencyCode) {
        return new Money(new BigDecimal(amount), Currency.getInstance(currencyCode));
    }

    public Money add(Money other) {
        requireSameCurrency(other);
        return new Money(this.amount.add(other.amount), this.currency);
    }

    public  Money subtract(Money other){
        requireSameCurrency(other);
        return  new Money(this.amount.subtract(other.amount), this.currency);
    }

    public Money negate (){
        return new Money(this.amount.negate(), this.currency);
    }

    public  boolean isNegative(){
        return  this.amount.signum() <0;
    }

    private void requireSameCurrency(Money other) {
        if (!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException("Khác loại tiền: " + this.currency + " và " + other.currency);
        }
    }
}
