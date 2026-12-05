
package com.hussain.bus.service;

import com.hussain.bus.model.Circle;
import com.hussain.bus.model.Rectangle;
import com.hussain.bus.model.Shape;

public class ShapeCalculator {

    public double calculateArea(Shape shape) {

        return switch (shape) {

            case Circle circle ->
                    Math.PI * circle.radius() * circle.radius();

            case Rectangle rectangle ->
                    rectangle.length() * rectangle.width();
        };
    }

    public String describeShape(Object object) {

        if (object instanceof Circle circle) {

            return "Circle with radius: "
                    + circle.radius();

        } else if (object instanceof Rectangle rectangle) {

            return "Rectangle with length: "
                    + rectangle.length()
                    + " and width: "
                    + rectangle.width();
        }

        return "Unknown shape";
    }
}
