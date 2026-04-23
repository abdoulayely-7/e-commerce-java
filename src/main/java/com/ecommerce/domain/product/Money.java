package com.ecommerce.domain.product;

import com.ecommerce.domain.exception.InvalidCurrencyException;
import com.ecommerce.domain.exception.InvalidMoneyException;

import java.math.BigDecimal;
import java.util.Objects;

public record Money (BigDecimal amount, String currency) {
    public Money{
        if (this == null) {
            throw new InvalidMoneyException("Money cannot be null");
        }

        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new InvalidMoneyException("Amount cannot be negative");
        }

        if (!currency.equals("FCFA") && !currency.equals("EUR")) {
            throw new InvalidCurrencyException("Currency must be FCFA or EUR");
        }

    }

    public Money add(Money other) {
        Objects.requireNonNull(other, "Money to add cannot be null");

        if (!this.currency.equals(other.currency)) {
            throw new InvalidMoneyException("Cannot add different currencies");
        }

        return new Money(this.amount.add(other.amount), this.currency);
    }
}
