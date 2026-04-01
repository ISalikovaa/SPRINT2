package ru.yandex.service;

import ru.yandex.model.Food;

public class ShoppingCart {

    private final Food[] products;
    public ShoppingCart(Food[] product) {
        this.products = product;
    }

    public double getTotalAmountWithoutDiscount() {
        double amountWithoutDiscount = 0.0;
        for (int i = 0; i < products.length; i++) {
            amountWithoutDiscount = amountWithoutDiscount + products[i].getAmount() * products[i].getPrice();
        }
        return amountWithoutDiscount;
    }

    public double getTotalAmountWithDiscount() {
        double amountWithDiscount = 0.0;
        for (int i = 0; i < products.length; i++) {
            if (products[i].getDiscount() != 0) {
                double amountWithoutDiscount = products[i].getAmount() * products[i].getPrice();
                double discount = (100 - products[i].getDiscount()) / 100;
                amountWithDiscount = amountWithDiscount + (amountWithoutDiscount * discount);
            } else {
                amountWithDiscount = amountWithDiscount + products[i].getAmount() * products[i].getPrice();
            }
        }
        return amountWithDiscount;
    }

    public double getTotalAmountVegetarianProductsWithoutDiscount() {
        double amountVegetarianProducts = 0.0;
        for (int i = 0; i < products.length; i++) {
            if (products[i].isVegetarian()) {
                amountVegetarianProducts = amountVegetarianProducts + products[i].getAmount() * products[i].getPrice();
            }
        }
        return amountVegetarianProducts;
    }
}