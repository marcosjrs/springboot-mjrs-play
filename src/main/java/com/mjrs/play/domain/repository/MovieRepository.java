package com.mjrs.play.domain.repository;
import com.mjrs.play.domain.dto.MovieDto;
import com.mjrs.play.domain.dto.UpdateMovieDto;
import java.util.List;

public interface MovieRepository {
    List<MovieDto> getAll();
    MovieDto getById(Long id);
    MovieDto save(MovieDto movieDto);
    MovieDto update(Long id, UpdateMovieDto updateMovieDto);
    boolean delete(Long id);
}
