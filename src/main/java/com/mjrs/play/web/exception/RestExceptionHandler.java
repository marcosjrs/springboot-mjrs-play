package com.mjrs.play.web.exception;
import com.mjrs.play.domain.exception.MovieNoExistsException;
import com.mjrs.play.domain.exception.MovieAlreadyExistsException;
import org.springframework.http.ResponseEntity;
import java.util.List;
import org.springframework.web.bind.MethodArgumentNotValidException;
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

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<Error>> handleException(MethodArgumentNotValidException ex) {
        List<Error> errors = ex.getBindingResult().getFieldErrors().stream()
                .map(fieldError -> new Error("validation-error", fieldError.getDefaultMessage()))
                .toList();
        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Error> handleException(Exception ex) {
        Error error = new Error("internal-error", ex.getMessage());
        return ResponseEntity.internalServerError().body(error);
    }
}
