package ru.urfu.anisimov.figures.app;

import ru.urfu.anisimov.figures.exception.EmptyHistoryException;
import ru.urfu.anisimov.figures.exception.InvalidFigureDimensionException;
import ru.urfu.anisimov.figures.model.CalculationResult;
import ru.urfu.anisimov.figures.model.Figure;
import ru.urfu.anisimov.figures.model.FigureType;
import ru.urfu.anisimov.figures.model.Rectangle;
import ru.urfu.anisimov.figures.model.RightTriangle;
import ru.urfu.anisimov.figures.service.FigureService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void menu() {
        System.out.println("\nМЕНЮ");
        System.out.println("1. Выполнить расчет");
        System.out.println("2. История расчетов (сортировка)");
        System.out.println("3. Демонстрация работы и исключений");
        System.out.println("4. О программе");
        System.out.println("5. Об авторе");
        System.out.println("6. Выход");
        System.out.print("Выберите действие 1-6: ");
    }

    public static void author() {
        System.out.println("\nОб авторе");
        System.out.println("Автор: Анисимов Данил РИ-250911");
    }

    public static void info() {
        System.out.println("\nИнформация о программе");
        System.out.println("Развитие программы расчёта гипотенузы (ЛР 2-6) с иерархией пакетов и обработкой исключений.");
        System.out.println("Корневой пакет: ru.urfu.anisimov.figures (подпакеты: app, model, service, exception).");
        System.out.println("Используются стандартные исключения (NumberFormatException, IllegalArgumentException)");
        System.out.println("и собственные: проверяемое EmptyHistoryException и непроверяемое InvalidFigureDimensionException.");
    }

    public static int readInt(Scanner scanner) {
        String raw = scanner.next();
        try {
            return Integer.parseInt(raw);
        } catch (NumberFormatException ex) {
            return -1;
        }
    }

    public static double readDouble(Scanner scanner, String text) {
        while (true) {
            System.out.print(text);
            String raw = scanner.next();
            try {
                return Double.parseDouble(raw);
            } catch (NumberFormatException ex) {
                System.out.println("Ошибка ввода (NumberFormatException): '" + raw + "' не является числом. Повторите попытку.");
            }
        }
    }

    public static void calculate(Scanner scanner, FigureService service) {
        FigureType selectedType;
        while (true) {
            System.out.println("\nВыберите фигуру:");
            System.out.println("1. " + FigureType.TRIANGLE.getTitle());
            System.out.println("2. " + FigureType.RECTANGLE.getTitle());
            System.out.print("Ваш выбор: ");
            int typeChoice = readInt(scanner);
            if (typeChoice == 1) {
                selectedType = FigureType.TRIANGLE;
                break;
            } else if (typeChoice == 2) {
                selectedType = FigureType.RECTANGLE;
                break;
            }
            System.out.println("Нет такого пункта. Введите 1 или 2");
        }

        while (true) {
            System.out.print("Введите цвет фигуры: ");
            String color = scanner.next();

            double firstSide;
            double secondSide;
            if (selectedType == FigureType.TRIANGLE) {
                firstSide = readDouble(scanner, "Введите первый катет: ");
                secondSide = readDouble(scanner, "Введите второй катет: ");
            } else {
                firstSide = readDouble(scanner, "Введите ширину: ");
                secondSide = readDouble(scanner, "Введите высоту: ");
            }

            try {
                Figure figure = service.createAndSaveFigure(selectedType, color, firstSide, secondSide);
                System.out.println("Результат: " + figure.getInfo());
                break;
            } catch (InvalidFigureDimensionException | IllegalArgumentException ex) {
                System.out.println("Ошибка параметров: " + ex.getMessage() + " Попробуйте снова.");
            }
        }
    }

    public static void showHistory(FigureService service) {
        try {
            List<CalculationResult> sorted = service.getSortedHistory();
            System.out.println("\nИстория расчетов (отсортирована по площади):");
            for (int i = 0; i < sorted.size(); i++) {
                System.out.println((i + 1) + ") " + sorted.get(i).formatResult());
            }
        } catch (EmptyHistoryException ex) {
            System.out.println("\nОбработано проверяемое исключение: " + ex.getMessage());
        }
    }

    public static void demo() {
        System.out.println("\n--- 1. Обычная работа программы ---");
        Figure[] figures = new Figure[4];
        figures[0] = new RightTriangle("Зеленый", 6, 8);
        figures[1] = new Rectangle("Желтый", 3, 4);
        figures[2] = new RightTriangle("Синий", 3, 4);
        figures[3] = new Rectangle("Черный", 4, 4);

        Arrays.sort(figures);
        for (int i = 0; i < figures.length; i++) {
            System.out.println(figures[i].getInfo());
        }

        List<CalculationResult> demoResults = new ArrayList<>();
        demoResults.add(new CalculationResult(FigureType.TRIANGLE, "Зеленый", 10.0, 24.0));
        demoResults.add(new CalculationResult(FigureType.RECTANGLE, "Желтый", 5.0, 12.0));
        demoResults.add(new CalculationResult(FigureType.TRIANGLE, "Синий", 5.0, 6.0));
        Collections.sort(demoResults);
        System.out.println("\nЗаписи (record) после сортировки:");
        for (int i = 0; i < demoResults.size(); i++) {
            System.out.println(demoResults.get(i).formatResult());
        }

        System.out.println("\n--- 2. Демонстрация обработки исключений ---");

        try {
            Double.parseDouble("abc");
        } catch (NumberFormatException ex) {
            System.out.println("[Стандартное NumberFormatException] Неверный формат числа: " + ex.getMessage());
        }

        try {
            new RightTriangle("", 3, 4);
        } catch (IllegalArgumentException ex) {
            System.out.println("[Стандартное IllegalArgumentException] " + ex.getMessage());
        }

        FigureService emptyService = new FigureService();
        try {
            emptyService.getSortedHistory();
        } catch (EmptyHistoryException ex) {
            System.out.println("[Собственное checked EmptyHistoryException] " + ex.getMessage());
        }

        try {
            new RightTriangle("Красный", -5, 4);
        } catch (InvalidFigureDimensionException ex) {
            System.out.println("[Собственное unchecked InvalidFigureDimensionException] " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FigureService service = new FigureService();
        boolean isRunning = true;

        while (isRunning) {
            menu();
            int choice = readInt(scanner);

            switch (choice) {
                case 1:
                    calculate(scanner, service);
                    break;
                case 2:
                    showHistory(service);
                    break;
                case 3:
                    demo();
                    break;
                case 4:
                    info();
                    break;
                case 5:
                    author();
                    break;
                case 6:
                    isRunning = false;
                    break;
                default:
                    System.out.println("Нет такого пункта. Введите число от 1 до 6");
                    break;
            }
        }
    }
}
