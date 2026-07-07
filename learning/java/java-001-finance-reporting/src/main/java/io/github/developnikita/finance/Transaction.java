package io.github.developnikita.finance;

import java.math.BigDecimal;

public record Transaction(
        TransactionType type,
        BigDecimal amount) {

}
