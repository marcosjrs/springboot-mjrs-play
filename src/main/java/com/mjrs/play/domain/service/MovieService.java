package com.mjrs.play.domain.service;

import com.mjrs.play.domain.repository.MovieRepository;
import com.mjrs.play.domain.dto.MovieDto;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class MovieService {
    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public List<MovieDto> getAll() {
        return movieRepository.getAll();
    }

    public MovieDto getById(Long id) {
        return movieRepository.getById(id);
    }

    public MovieDto save(MovieDto movieDto) {
        return movieRepository.save(movieDto);
    }
}
