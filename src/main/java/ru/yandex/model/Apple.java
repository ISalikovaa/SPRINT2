package ru.yandex.model;

import static ru.yandex.model.constants.Colour.COLOUR_RED;
import static ru.yandex.model.constants.Discount.DISCOUNT_APPLE_COLOUR_RED;

public class Apple extends Food {
    private String colour;

    public Apple(int amount, double price, String colour) {
        super(amount, price, true);
        this.colour = colour;
    }

    @Override
    public double getDiscount() {
        if (this.colour.equals(COLOUR_RED)) {
            return DISCOUNT_APPLE_COLOUR_RED;
        }
        return 0.0;
    }
}