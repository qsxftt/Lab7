package ru.urfu.anisimov.figures.model;

import ru.urfu.anisimov.figures.exception.InvalidFigureDimensionException;

import java.util.Objects;

public class RightTriangle extends Figure {
    private double a;
    private double b;

    public RightTriangle(String color, double a, double b) {
        super(FigureType.TRIANGLE, color);
        if (a <= 0) {
            throw new InvalidFigureDimensionException("Первый катет должен быть больше 0, передано: " + a); // КИДАЕМ: сторона <= 0
        }
        if (b <= 0) {
            throw new InvalidFigureDimensionException("Второй катет должен быть больше 0, передано: " + b); // КИДАЕМ: сторона <= 0
        }
        this.a = a;
        this.b = b;
    }

    public double getA() {
        return a;
    }

    public void setA(double a) {
        if (a <= 0) {
            throw new InvalidFigureDimensionException("Катет должен быть больше 0, передано: " + a); // КИДАЕМ: сторона <= 0
        }
        this.a = a;
    }

    public double getB() {
        return b;
    }

    public void setB(double b) {
        if (b <= 0) {
            throw new InvalidFigureDimensionException("Катет должен быть больше 0, передано: " + b); // КИДАЕМ: сторона <= 0
        }
        this.b = b;
    }

    public double calculateHypotenuse() {
        return Math.sqrt(a * a + b * b);
    }

    @Override
    public double calculateArea() {
        return (a * b) / 2.0;
    }

    @Override
    public String getInfo() {
        return super.getInfo()
                + ", катеты: " + a + " и " + b
                + ", " + getType().getLineName() + ": " + calculateHypotenuse()
                + ", площадь: " + calculateArea();
    }

    @Override
    public String toString() {
        return "RightTriangle{" +
                "name='" + getName() + '\'' +
                ", color='" + getColor() + '\'' +
                ", a=" + a +
                ", b=" + b +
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
        RightTriangle that = (RightTriangle) other;
        return a == that.a && b == that.b;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), a, b);
    }
}
