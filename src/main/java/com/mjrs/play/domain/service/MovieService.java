package com.mjrs.play.domain.service;

import com.mjrs.play.domain.repository.MovieRepository;

import dev.langchain4j.agent.tool.Tool;

import com.mjrs.play.domain.dto.MovieDto;
import com.mjrs.play.domain.dto.UpdateMovieDto;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class MovieService {
    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @Tool("Busca todas las películas que existen dentro de la plataforma")
    public List<MovieDto> getAll() {
        return movieRepository.getAll();
    }

    public MovieDto getById(Long id) {
        return movieRepository.getById(id);
    }

    public MovieDto save(MovieDto movieDto) {
        return movieRepository.save(movieDto);
    }

    public MovieDto update(Long id, UpdateMovieDto updateMovieDto) {
        return movieRepository.update(id, updateMovieDto);
    }

    public boolean delete(Long id) {
        return movieRepository.delete(id);
    }
}
