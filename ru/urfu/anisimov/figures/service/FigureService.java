package ru.urfu.anisimov.figures.service;

import ru.urfu.anisimov.figures.exception.EmptyHistoryException;
import ru.urfu.anisimov.figures.model.CalculationResult;
import ru.urfu.anisimov.figures.model.Figure;
import ru.urfu.anisimov.figures.model.FigureType;
import ru.urfu.anisimov.figures.model.Rectangle;
import ru.urfu.anisimov.figures.model.RightTriangle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FigureService {
    private final List<CalculationResult> history = new ArrayList<>();

    public Figure createAndSaveFigure(FigureType type, String color, double firstSide, double secondSide) {
        if (type == null) {
            throw new IllegalArgumentException("Тип фигуры не может быть null"); // КИДАЕМ: тип null
        }

        Figure figure;
        double mainLine;

        switch (type) {
            case TRIANGLE:
                RightTriangle triangle = new RightTriangle(color, firstSide, secondSide);
                mainLine = triangle.calculateHypotenuse();
                figure = triangle;
                break;
            case RECTANGLE:
                Rectangle rectangle = new Rectangle(color, firstSide, secondSide);
                mainLine = rectangle.calculateDiagonal();
                figure = rectangle;
                break;
            default:
                throw new IllegalArgumentException("Неизвестный тип фигуры: " + type); // КИДАЕМ: неизвестный тип
        }

        CalculationResult result = new CalculationResult(
                figure.getType(),
                figure.getColor(),
                mainLine,
                figure.calculateArea()
        );
        history.add(result);
        return figure;
    }

    public List<CalculationResult> getSortedHistory() throws EmptyHistoryException { // ПРЕДУПРЕЖДАЕМ: пустая история
        if (history.isEmpty()) {
            throw new EmptyHistoryException("История расчетов пока пуста. Сначала выполните хотя бы один расчет."); // КИДАЕМ: пустая история
        }

        List<CalculationResult> sorted = new ArrayList<>(history);
        Collections.sort(sorted);
        return sorted;
    }
}
