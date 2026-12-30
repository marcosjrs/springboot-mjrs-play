package com.mjrs.play.web.exception;
import com.mjrs.play.domain.exception.MovieNoExistsException;
import com.mjrs.play.domain.exception.MovieAlreadyExistsException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class RestExceptionHandler {
    
    @ExceptionHandler(MovieAlreadyExistsException.class)
    public ResponseEntity<Error> handleMovieAlreadyExistsException(MovieAlreadyExistsException ex) {
        Error error = new Error("movie-already-exists", ex.getMessage());
        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(MovieNoExistsException.class)
    public ResponseEntity<Error> handleMovieNoExistsException(MovieNoExistsException ex) {
        Error error = new Error("movie-no-exists", ex.getMessage());
        return ResponseEntity.badRequest().body(error);
    }
}
