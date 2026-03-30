package ru.yandex.service;

import ru.yandex.model.Food;

public class ShoppingCart {

    private final Food[] product;
    public ShoppingCart(Food[] product) {
        this.product = product;
    }

    public double getTotalAmountWithoutDiscount() {
        double amountWithoutDiscount = 0.0;
        for (int i = 0; i < product.length; i++) {
            amountWithoutDiscount = amountWithoutDiscount + product[i].getAmount() * product[i].getPrice();
        }
        return amountWithoutDiscount;
    }

    public double getTotalAmountWithDiscount() {
        double amountWithDiscount = 0.0;
        for (int i = 0; i < product.length; i++) {
            if (product[i].getDiscount() != 0) {
                double amountWithoutDiscount = product[i].getAmount() * product[i].getPrice();
                double discount = (100 - product[i].getDiscount()) / 100;
                amountWithDiscount = amountWithDiscount + (amountWithoutDiscount * discount);
            } else {
                amountWithDiscount = amountWithDiscount + product[i].getAmount() * product[i].getPrice();
            }
        }
        return amountWithDiscount;
    }

    public double getTotalAmountVegetarianProductsWithoutDiscount() {
        double amountVegetarianProducts = 0.0;
        for (int i = 0; i < product.length; i++) {
            if (product[i].isVegetarian()) {
                amountVegetarianProducts = amountVegetarianProducts + product[i].getAmount() * product[i].getPrice();
            }
        }
        return amountVegetarianProducts;
    }
}