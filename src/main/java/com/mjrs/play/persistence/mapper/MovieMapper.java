package com.mjrs.play.persistence.mapper;

import com.mjrs.play.domain.dto.MovieDto;
import com.mjrs.play.persistence.entity.MovieEntity;

import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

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
    MovieEntity toEntity(MovieDto dto);
}