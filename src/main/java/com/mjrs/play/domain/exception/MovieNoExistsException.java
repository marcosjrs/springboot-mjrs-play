package com.mjrs.play.domain.exception;

public class MovieNoExistsException extends RuntimeException {
    public MovieNoExistsException(Long id) {
        super("Movie not found: '" + id + "'.");
    }
}
