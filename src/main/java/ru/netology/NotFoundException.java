package ru.netology;



public class NotFoundException extends RuntimeException {
    public NotFoundException() {
        super("Post not found");
    }

    public NotFoundException(String message) {
        super(message);
    }
}
