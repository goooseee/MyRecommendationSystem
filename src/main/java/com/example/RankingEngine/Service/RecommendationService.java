package com.example.RankingEngine.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import com.example.RankingEngine.DTO.ResponseDTO;
import com.example.RankingEngine.DTO.ScoredMovieDTO;
import com.example.RankingEngine.Entity.Movie;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
@Service
@Slf4j
@RequiredArgsConstructor
public class RecommendationService {
	
	private final GenerateCandidate generateCandidate;
	
    private final RankingEngine rankingEngine;

    @Cacheable(value = "recommendations", key = "#userId")
	public ResponseDTO getRecommend(Long userId){	
		
		log.atInfo().log("[RecomendationService] Cache MISS for user {}. Calculating recommendations...", userId);
		
		List<Movie> candidates = generateCandidate.getCandidate( userId );
		
		List<ScoredMovieDTO> scoredMovie = rankingEngine.calculateWeights( userId, candidates );
		
		List<Long> movieId = scoredMovie.stream().map( s -> s.movieId() ) .toList();
		
		return convert( userId, movieId );
	}
	
	private ResponseDTO convert (Long userId, List<Long> movieId) {
		
		
		return new ResponseDTO( userId, movieId );
	}
}
