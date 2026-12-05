
package com.hussain.bus.model;

public record Circle(double radius) implements Shape {

    public Circle {
        if (radius <= 0) {
            throw new IllegalArgumentException(
                    "Radius must be greater than zero"
            );
        }
    }
}
