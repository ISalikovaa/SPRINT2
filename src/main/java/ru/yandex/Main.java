package ru.yandex;

import ru.yandex.model.Apple;
import ru.yandex.model.Food;
import ru.yandex.model.Meat;
import ru.yandex.service.ShoppingCart;

import static ru.yandex.model.constants.Colour.COLOUR_GREEN;
import static ru.yandex.model.constants.Colour.COLOUR_RED;

public class Main {
    public static void main(String[] args) {
        Food meat = new Meat(5, 100);
        Food appleRed = new Apple(10, 50, COLOUR_RED);
        Food appleGreen = new Apple(8, 60, COLOUR_GREEN);

        Food[] products = new Food[]{meat, appleRed, appleGreen};

        ShoppingCart cart = new ShoppingCart(products);

        System.out.println("1) Общая сумма товаров в корзине без скидки = " + cart.getTotalAmountWithoutDiscount());
        System.out.println("2) Общая сумма товаров в корзине со скидкой = " + cart.getTotalAmountWithDiscount());
        System.out.println("3) Общая сумма всех вегетарианских продуктов в корзине без скидки = " + cart.getTotalAmountVegetarianProductsWithoutDiscount());
    }
}