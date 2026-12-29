package com.mjrs.play.domain.repository;
import com.mjrs.play.domain.dto.MovieDto;
import java.util.List;

public interface MovieRepository {
    List<MovieDto> getAll();
    MovieDto getById(Long id);
    MovieDto save(MovieDto movieDto);
}
