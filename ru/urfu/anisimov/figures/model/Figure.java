package ru.urfu.anisimov.figures.model;

import java.util.Objects;

public abstract class Figure implements Comparable<Figure> {
    private FigureType type;
    private String color;

    public Figure(FigureType type, String color) {
        if (type == null) {
            throw new IllegalArgumentException("Тип фигуры не может быть null"); // КИДАЕМ: тип null
        }
        if (color == null || color.trim().isEmpty()) {
            throw new IllegalArgumentException("Цвет фигуры не может быть пустым"); // КИДАЕМ: пустой цвет
        }
        this.type = type;
        this.color = color;
    }

    public FigureType getType() {
        return type;
    }

    public void setType(FigureType type) {
        if (type == null) {
            throw new IllegalArgumentException("Тип фигуры не может быть null"); // КИДАЕМ: тип null
        }
        this.type = type;
    }

    public String getName() {
        return type.getTitle();
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        if (color == null || color.trim().isEmpty()) {
            throw new IllegalArgumentException("Цвет фигуры не может быть пустым"); // КИДАЕМ: пустой цвет
        }
        this.color = color;
    }

    public abstract double calculateArea();

    public String getInfo() {
        return "Фигура: " + type.getTitle() + ", цвет: " + color;
    }

    @Override
    public int compareTo(Figure other) {
        if (this.calculateArea() < other.calculateArea()) {
            return -1;
        }
        if (this.calculateArea() > other.calculateArea()) {
            return 1;
        }
        return 0;
    }

    @Override
    public String toString() {
        return "Figure{" +
                "type=" + type +
                ", color='" + color + '\'' +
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
        Figure figure = (Figure) other;
        return type == figure.type && Objects.equals(color, figure.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, color);
    }
}
