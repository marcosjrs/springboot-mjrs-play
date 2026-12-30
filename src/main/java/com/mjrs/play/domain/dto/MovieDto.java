package com.mjrs.play.domain.dto;

import java.time.LocalDate;
import com.mjrs.play.domain.Gender;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;

public record MovieDto(
        Long id,

        @NotBlank(message = "Title must not be blank")
        String title,

        @Max(value = 240, message = "Duration must be at most 240")
        Integer duration,

        Gender genre,

        @PastOrPresent(message = "Release date must be in the past or present")
        LocalDate releaseDate,

        @Min(value = 0, message = "Rating must be at least 0")
        @Max(value = 5, message = "Rating must be at most 5")
        Double rating) {
}
