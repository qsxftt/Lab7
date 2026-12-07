package ru.urfu.anisimov.figures.exception;

// СВОЯ (непроверяемая): сторона <= 0
public class InvalidFigureDimensionException extends RuntimeException {
    public InvalidFigureDimensionException(String message) {
        super(message);
    }
}
