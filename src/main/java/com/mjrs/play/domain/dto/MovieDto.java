package com.mjrs.play.domain.dto;

import java.time.LocalDate;
import com.mjrs.play.domain.Gender;

public record MovieDto(
        String title,
        Integer duration,
        Gender genre,
        LocalDate releaseDate,
        Double rating) {

}
