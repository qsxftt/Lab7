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
        String actionText;
        switch (type) {
            case TRIANGLE:
                actionText = "Расчёт гипотенузы";
                break;
            case RECTANGLE:
                actionText = "Расчёт диагонали";
                break;
            default:
                actionText = "Расчёт";
                break;
        }
        return actionText + " (" + type.getTitle() + ", цвет: " + color + "): "
                + type.getLineName() + " = " + mainLine + ", площадь = " + area;
    }
}
