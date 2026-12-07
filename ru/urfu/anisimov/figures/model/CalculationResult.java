package ru.urfu.anisimov.figures.model;

public record CalculationResult(
        FigureType type,
        String color,
        double mainLine,
        double area
) implements Comparable<CalculationResult> {
    @Override
    public int compareTo(CalculationResult other) {
        if (this.area < other.area) {
            return -1;
        }
        if (this.area > other.area) {
            return 1;
        }
        return 0;
    }

    public String formatResult() {
        String actionText = switch (type) {
            case TRIANGLE -> "Расчёт гипотенузы";
            case RECTANGLE -> "Расчёт диагонали";
            default -> "Расчёт";
        };
        return actionText + " (" + type.getTitle() + ", цвет: " + color + "): "
                + type.getLineName() + " = " + mainLine + ", площадь = " + area;
    }
}
