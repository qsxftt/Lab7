package ru.urfu.anisimov.figures.model;

public enum FigureType {
    TRIANGLE("Прямоугольный треугольник", "гипотенуза"),
    RECTANGLE("Прямоугольник", "диагональ");

    private final String title;
    private final String lineName;

    FigureType(String title, String lineName) {
        this.title = title;
        this.lineName = lineName;
    }

    public String getTitle() {
        return title;
    }

    public String getLineName() {
        return lineName;
    }
}
