package com.ecommerce.domain.product;

import com.ecommerce.domain.exception.InvalidProductException;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public class Product {

    private final UUID id;
    private final SKU sku;
    private final String name;
    private Money price;

    public Product(SKU sku, String name, Money price) {
        if (sku == null) {
            throw new InvalidProductException("SKU cannot be null");
        }

        if (name == null || name.isBlank()) {
            throw new InvalidProductException("Name cannot be empty");
        }

        if (price == null) {
            throw new InvalidProductException("Price cannot be null");
        }

        this.id = UUID.randomUUID();
        this.sku = sku;
        this.name = name;
        this.price = price;
    }

    public void applyDiscount(BigDecimal percentage) {
        Objects.requireNonNull(percentage, "Percentage cannot be null");

        if (percentage.compareTo(BigDecimal.valueOf(0.1)) < 0 ||
                percentage.compareTo(BigDecimal.valueOf(100)) > 0) {
            throw new InvalidProductException("Percentage must be between 0.1 and 100");
        }

        BigDecimal discount = price.amount()
                .multiply(percentage)
                .divide(BigDecimal.valueOf(100));

        BigDecimal newAmount = price.amount().subtract(discount);

        this.price = new Money(newAmount, price.currency());
    }

    public UUID getId() { return id; }
    public SKU getSku() { return sku; }
    public String getName() { return name; }
    public Money getPrice() { return price; }
}