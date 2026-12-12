package com.miniwallet;

import java.math.BigDecimal;

public class Main {
    enum Currency { VND, USD }

    enum Side { DEBIT, CREDIT }

    record Money(BigDecimal amount, Currency currency) {
        Money add(Money other) {
            if (currency != other.currency) {
                throw new IllegalArgumentException(
                        "Khác loại tiền: " + currency + " và " + other.currency);
            }
            return new Money(amount.add(other.amount), currency);
        }
    }

    record Entry(String account, Side side, Money money) {}

    static boolean isBalanced(Entry debit, Entry credit) {
        return debit.side() == Side.DEBIT
                && credit.side() == Side.CREDIT
                && debit.money().currency() == credit.money().currency()
                && debit.money().amount().compareTo(credit.money().amount()) == 0;
    }

    public static void main(String[] args) {
        var m = new Money(new BigDecimal("150000"), Currency.VND);
        System.out.println(m);

        // Bẫy 1: số thực
        System.out.println(0.1 + 0.2);
        System.out.println(new BigDecimal("0.1").add(new BigDecimal("0.2")));

        // Bẫy 2: so sánh chuỗi
        String a = "VND";
        String b = new String("VND");
        System.out.println(a == b);
        System.out.println(a.equals(b));

        // Bẫy 3: BigDecimal
        System.out.println(new BigDecimal("2.0").equals(new BigDecimal("2.00")));
        System.out.println(new BigDecimal("2.0").compareTo(new BigDecimal("2.00")));

        // Bài tập: A chuyển 100.000 VND cho B
        var amount = new Money(new BigDecimal("100000"), Currency.VND);
        var debitA = new Entry("wallet-A", Side.DEBIT, amount);
        var creditB = new Entry("wallet-B", Side.CREDIT, amount);
        System.out.println(isBalanced(debitA, creditB));

        // Lệch số tiền (200000.00 so với 100000) và khác loại tiền
        var creditWrong = new Entry("wallet-B", Side.CREDIT,
                new Money(new BigDecimal("200000.00"), Currency.VND));
        System.out.println(isBalanced(debitA, creditWrong));

        // 100000 so với 100000.00 vẫn cân nhờ compareTo
        var creditSameValue = new Entry("wallet-B", Side.CREDIT,
                new Money(new BigDecimal("100000.00"), Currency.VND));
        System.out.println(isBalanced(debitA, creditSameValue));

        // Cộng khác loại tiền sẽ ném lỗi
        m.add(new Money(BigDecimal.ONE, Currency.USD));
    }
}