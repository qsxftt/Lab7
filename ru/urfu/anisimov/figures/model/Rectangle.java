package ru.urfu.anisimov.figures.model;

import ru.urfu.anisimov.figures.exception.InvalidFigureDimensionException;

import java.util.Objects;

public class Rectangle extends Figure {
    private double width;
    private double height;

    public Rectangle(String color, double width, double height) {
        super(FigureType.RECTANGLE, color);
        if (width <= 0) {
            throw new InvalidFigureDimensionException("Ширина должна быть больше 0, передано: " + width); // КИДАЕМ: сторона <= 0
        }
        if (height <= 0) {
            throw new InvalidFigureDimensionException("Высота должна быть больше 0, передано: " + height); // КИДАЕМ: сторона <= 0
        }
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        if (width <= 0) {
            throw new InvalidFigureDimensionException("Ширина должна быть больше 0, передано: " + width); // КИДАЕМ: сторона <= 0
        }
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        if (height <= 0) {
            throw new InvalidFigureDimensionException("Высота должна быть больше 0, передано: " + height); // КИДАЕМ: сторона <= 0
        }
        this.height = height;
    }

    public double calculateDiagonal() {
        return Math.sqrt(width * width + height * height);
    }

    @Override
    public double calculateArea() {
        return width * height;
    }

    @Override
    public String getInfo() {
        return super.getInfo()
                + ", стороны: " + width + " и " + height
                + ", " + getType().getLineName() + ": " + calculateDiagonal()
                + ", площадь: " + calculateArea();
    }

    @Override
    public String toString() {
        return "Rectangle{" +
                "name='" + getName() + '\'' +
                ", color='" + getColor() + '\'' +
                ", width=" + width +
                ", height=" + height +
                '}';
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        if (!super.equals(other)) {
            return false;
        }
        Rectangle that = (Rectangle) other;
        return width == that.width && height == that.height;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), width, height);
    }
}
