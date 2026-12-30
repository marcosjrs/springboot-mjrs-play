package com.mjrs.play.persistence;

import com.mjrs.play.domain.repository.MovieRepository;
import com.mjrs.play.domain.exception.MovieNoExistsException;
import com.mjrs.play.domain.exception.MovieAlreadyExistsException;
import com.mjrs.play.persistence.crud.CrudMovieEntity;
import com.mjrs.play.persistence.entity.MovieEntity;
import com.mjrs.play.domain.dto.MovieDto;
import com.mjrs.play.domain.dto.UpdateMovieDto;
import com.mjrs.play.persistence.mapper.MovieMapper;
import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public class MovieEntityRepository implements MovieRepository {
    private final CrudMovieEntity crudMovieEntity;
    private final MovieMapper movieMapper;

    public MovieEntityRepository(CrudMovieEntity crudMovieEntity, MovieMapper movieMapper) {
        this.crudMovieEntity = crudMovieEntity;
        this.movieMapper = movieMapper;
    }

    @Override
    public List<MovieDto> getAll() {
        return this.movieMapper.toDto(this.crudMovieEntity.findAll());
    }

    @Override
    public MovieDto getById(Long id) {
        MovieEntity movieEntity = this.crudMovieEntity.findById(id).orElse(null);
        return this.movieMapper.toDto(movieEntity);
    }

    @Override
    public MovieDto save(MovieDto movieDto) {
        if(this.crudMovieEntity.findFirstByTitle(movieDto.title()) != null) {
            throw new MovieAlreadyExistsException(movieDto.title());
        }
        MovieEntity movieEntity = this.movieMapper.toEntity(movieDto);
        movieEntity.setState("D");

        MovieEntity savedMovieEntity = this.crudMovieEntity.save(movieEntity);
        return this.movieMapper.toDto(savedMovieEntity);
    }
    
    @Override
    public MovieDto update(Long id, UpdateMovieDto updateMovieDto) {
        MovieEntity movieEntity = this.crudMovieEntity.findById(id).orElse(null);
        if (movieEntity == null) {
            throw new MovieNoExistsException(id);
        }

        this.movieMapper.updateEntityFromDto(updateMovieDto, movieEntity);
        MovieEntity updatedMovieEntity = this.crudMovieEntity.save(movieEntity);

        return this.movieMapper.toDto(updatedMovieEntity);
    }

    @Override
    public boolean delete(Long id) {
        if (!this.crudMovieEntity.existsById(id)) {
            throw new MovieNoExistsException(id);
        }
        this.crudMovieEntity.deleteById(id);
        return true;
    }
}
