package io.github.developnikita.finance;

import java.math.BigDecimal;
import java.util.List;

public final class FinanceCalculator {
    public BigDecimal totalIncome(List<Transaction> transactions) {
        return transactions.stream()
                .filter(t -> t.type().equals(TransactionType.INCOME))
                .map(Transaction::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
