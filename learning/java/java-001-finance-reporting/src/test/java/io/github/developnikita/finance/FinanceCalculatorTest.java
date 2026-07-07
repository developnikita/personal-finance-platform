package io.github.developnikita.finance;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FinanceCalculatorTest {
    private final FinanceCalculator calculator = new FinanceCalculator();

    @Test
    void calculatesTotalIncome() {
        var transactions = List.of(
                new Transaction(
                        TransactionType.INCOME,
                        new BigDecimal("100.50")),
                new Transaction(
                        TransactionType.EXPENSE,
                        new BigDecimal("20.00")),
                new Transaction(
                        TransactionType.INCOME,
                        new BigDecimal("49.50")));

        var totalIncome = calculator.totalIncome(transactions);

        assertEquals(new BigDecimal("150.00"), totalIncome);
    }
}
