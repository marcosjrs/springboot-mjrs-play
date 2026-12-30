package com.mjrs.play.domain.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;

// DTO limitando los campos que se pueden actualizar, como ejemplo solo título, fecha de lanzamiento y calificación
public record UpdateMovieDto(

        @NotBlank(message = "Title must not be blank")
        String title,

        @PastOrPresent(message = "Release date must be in the past or present")
        LocalDate releaseDate,

        @Min(value = 0, message = "Rating must be at least 0")
        @Max(value = 5, message = "Rating must be at most 5")
        Double rating
) {
}
