package ru.urfu.anisimov.figures.exception;

// СВОЯ (проверяемая): пустая история
public class EmptyHistoryException extends Exception {
    public EmptyHistoryException(String message) {
        super(message);
    }
}
