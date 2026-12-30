package com.mjrs.play.web.controller;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import java.util.List;
import org.springframework.http.ResponseEntity;
import io.swagger.v3.oas.annotations.media.Content;
import org.springframework.http.HttpStatus;
import com.mjrs.play.domain.dto.SuggestRequestDto;
import com.mjrs.play.domain.service.MjrsPlayAiService;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.mjrs.play.domain.service.MovieService;

import jakarta.validation.Valid;

import com.mjrs.play.domain.dto.MovieDto;
import com.mjrs.play.domain.dto.UpdateMovieDto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/movies") 
@Tag(name = "Movies", description = "Endpoints for managing movies")
public class MovieController {
    private final MovieService movieService;
    private final MjrsPlayAiService aiService;

    public MovieController(MovieService movieService, MjrsPlayAiService mjrsPlayAiService) {
        this.movieService = movieService;
        this.aiService = mjrsPlayAiService;
    }
    
    @GetMapping
    public ResponseEntity<List<MovieDto>> getAll(){
        List<MovieDto> movies = this.movieService.getAll();
        return ResponseEntity.ok(movies);
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Get movie by ID",
        description = "Retrieve a movie by its ID",
        responses = {
            @ApiResponse(responseCode = "200", description = "Movie found"),
            @ApiResponse(responseCode = "404", description = "Movie not found", content=@Content)
        }
    )
    public ResponseEntity<MovieDto> getById(@Parameter(description = "ID of the movie to retrieve") @PathVariable Long id){
        MovieDto movieDto = this.movieService.getById(id);
        if (movieDto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(movieDto);
    }

    @PostMapping
    @Operation(summary = "Add a new movie", description = "Create a new movie with the provided details")
    public ResponseEntity<MovieDto> add(@RequestBody @Valid MovieDto movieDto) {
        MovieDto savedMovieDto = this.movieService.save(movieDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedMovieDto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a movie", description = "Update the details of an existing movie by its ID")
    public ResponseEntity<MovieDto> update(@PathVariable Long id, @RequestBody @Valid UpdateMovieDto updateMovieDto) {
        MovieDto updatedMovieDto = this.movieService.update(id, updateMovieDto);
        if (updatedMovieDto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedMovieDto);
    }

    @Operation(summary = "Delete a movie", description = "Delete an existing movie by its ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean deleted = this.movieService.delete(id);
        if (!deleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Generate movie suggestions", description = "Generate movie suggestions based on user preferences")
    @PostMapping("/suggest")    
    public ResponseEntity<String> generateMoviesSuggestion(@RequestBody SuggestRequestDto suggestRequestDto) {
        String suggestion = this.aiService.generateMoviesSuggestion(suggestRequestDto.userPreferences());
        return ResponseEntity.ok(suggestion);
    }
    
}
