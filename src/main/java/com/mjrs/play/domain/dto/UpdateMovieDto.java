package com.mjrs.play.domain.dto;

import java.time.LocalDate;

// DTO limitando los campos que se pueden actualizar, como ejemplo solo título, fecha de lanzamiento y calificación
public record UpdateMovieDto(
        String title,
        LocalDate releaseDate,
        Double rating) {
}
