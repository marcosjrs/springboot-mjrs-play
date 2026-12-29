package com.mjrs.play.persistence.mapper;

import com.mjrs.play.domain.dto.MovieDto;
import com.mjrs.play.domain.dto.UpdateMovieDto;
import com.mjrs.play.persistence.entity.MovieEntity;

import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = { GenderMapper.class })
public interface MovieMapper {

    @Mapping(source = "title", target = "title")
    @Mapping(source = "duration", target = "duration")
    @Mapping(source = "gender", target = "genre", qualifiedByName = "stringToGender")
    @Mapping(source = "movieDate", target = "releaseDate")
    @Mapping(source = "clasification", target = "rating")
    MovieDto toDto(MovieEntity entity);

    List<MovieDto> toDto(Iterable<MovieEntity> entities);

    @InheritInverseConfiguration
    @Mapping(source = "genre", target = "gender", qualifiedByName = "genderToString")
    @Mapping(target = "state", ignore = true)
    MovieEntity toEntity(MovieDto dto);

    @Mapping(source = "title", target = "title")
    @Mapping(source = "releaseDate", target = "movieDate")
    @Mapping(source = "rating", target = "clasification")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "duration", ignore = true)
    @Mapping(target = "gender", ignore = true)
    @Mapping(target = "state", ignore = true)
    void updateEntityFromDto(UpdateMovieDto dto, @MappingTarget MovieEntity entity);
}