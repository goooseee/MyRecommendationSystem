package com.example.RecomendationSystem.Mapper;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.RecomendationSystem.DTO.ResponseDTO;
import com.example.RecomendationSystem.Entity.Movie;
import com.example.RecomendationSystem.Repository.MovieRepository;
import com.example.RecomendationSystem.Service.MovieService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ResponseDTOtoMovie {
	
	private final MovieRepository movieRepository;
	
	public List<Movie> mapToMovie(ResponseDTO dto){
		return movieRepository.findAllById( dto.getMoviesId() );
	}
	
}
