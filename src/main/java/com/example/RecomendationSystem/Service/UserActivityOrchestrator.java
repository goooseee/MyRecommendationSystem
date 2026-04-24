package com.example.RecomendationSystem.Service;

import java.util.List;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionalEventListener;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.example.RecomendationSystem.Clients.ScoringClient;
import com.example.RecomendationSystem.Config.RabbitMQConfig;
import com.example.RecomendationSystem.DTO.CreateHistoryRequestDTO;
import com.example.RecomendationSystem.Entity.Movie;
import com.example.RecomendationSystem.Entity.User;
import com.example.RecomendationSystem.Entity.WatchedHistory;
import com.example.RecomendationSystem.Entity.Enum.CountStatus;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserActivityOrchestrator {
	
	private final RabbitTemplate rabbitTemplate;
	
	private final MovieService movieService;
	
	private final WatchedHistoryService watchedHistoryService;
	
	private final UserService userService;
	@Transactional
	public void whenWatchedMovie(CreateHistoryRequestDTO requestDTO) {
		long id = userService.getUserIdFromContext();
		User user = userService.getUserById( id );
		
		Movie movie = movieService.getById( requestDTO.getMovieId() );
		
		watchedHistoryService.addHistory( user, requestDTO, movie );
		
		List<WatchedHistory> histories = watchedHistoryService.getHistory( user.getId() );

		TransactionSynchronizationManager.registerSynchronization( new TransactionSynchronization() {
			@Override
			public void afterCommit() {
				rabbitTemplate.convertAndSend(RabbitMQConfig.SCORING_EXCHANGE,
						RabbitMQConfig.SCORING_ROUTING_KEY,
						user.getId() );
			}
		} );
		
//		scoringClient.calculate( user.getId() );
				
		histories.forEach( t -> t.setStatus( CountStatus.Count ) );
		
		watchedHistoryService.saveAll( histories );
		
		log.atDebug().log("Preference user = {} was update", user.getUsername());
	}

}
