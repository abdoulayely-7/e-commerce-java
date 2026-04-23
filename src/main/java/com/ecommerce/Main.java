package com.ecommerce;

import com.ecommerce.domain.product.Money;
import com.ecommerce.domain.product.Product;
import com.ecommerce.domain.product.SKU;

import java.math.BigDecimal;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try {
            Money price = new Money(new BigDecimal("10000"), "FCFA");
            SKU sku = new SKU("ABC-12345");

            Product product = new Product(sku, "Laptop", price);

            product.applyDiscount(new BigDecimal("10"));

            System.out.println("New price: " + product.getPrice());

            // TEST FAIL
            new Money(new BigDecimal("-100"), "FCFA");

        } catch (Exception e) {
            System.out.println("Erreur capturée : " + e.getMessage());
        }
    }
}