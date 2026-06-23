package com.example.RankingEngine.Listener;

import java.util.List;

import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.example.RankingEngine.Configuration.RabbitMQConfig;
import com.example.RankingEngine.Entity.UserPreference;
import com.example.RankingEngine.Entity.UserWatchedMovie;
import com.example.RankingEngine.Service.InterestScoringService;
import com.example.RankingEngine.Service.MovieService;
import com.example.RankingEngine.Service.RedisService;
import com.example.RankingEngine.Service.UserPreferenceService;
import com.example.RankingEngine.Service.UserWatchedMovieService;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class ScoringListener {
	
	private final InterestScoringService scoringService;
	private final UserPreferenceService preferenceService;
	private final UserWatchedMovieService watchedMovieService;
	private final RedisService redisService;
	
	@RabbitListener(queues = RabbitMQConfig.SCORING_QUEUE)
	public void handleScoring(Long userId) {
		List<UserPreference> preferences = preferenceService.getByUserId( userId );
		List<UserWatchedMovie> watchedMovies = watchedMovieService.getAllByUser( userId );
		preferenceService.saveAll(scoringService.calculateInterest( preferences, userId, watchedMovies ));
		redisService.deleteDataRedis( userId );
	}
	
}
