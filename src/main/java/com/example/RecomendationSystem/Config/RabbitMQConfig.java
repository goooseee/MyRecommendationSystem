package com.example.RecomendationSystem.Config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
	
	public static final String MOVIE_EXCHANGE = "movie.exchange";
	public static final String MOVIE_QUEUE = "movie.sync.queue";
	public static final String MOVIE_ROUTING_KEY = "movie.created";
	
	@Bean
	public Queue movieQueue() {
		return new Queue(MOVIE_QUEUE,true);
	}
	@Bean
	public DirectExchange movieExchange() {
		return new DirectExchange( MOVIE_EXCHANGE );
	}
	@Bean
	public Binding movieBinding(Queue movieQueue, DirectExchange movieExchange) {
		return BindingBuilder.bind( movieQueue ).to( movieExchange ).with( MOVIE_ROUTING_KEY );
	}
	
	public static final String SCORING_EXCHANGE = "scoring.exchange";
	public static final String SCORING_QUEUE = "scoring.sync.queue";
	public static final String SCORING_ROUTING_KEY = "scoring.update";
	
	@Bean
	public Queue scoringQueue() {
		return new Queue(SCORING_QUEUE,true);
	}
	@Bean
	public DirectExchange scoringExchange() {
		return new DirectExchange( SCORING_EXCHANGE );
	}
	@Bean
	public Binding scoringBinding(Queue scoringQueue, DirectExchange scoringExchange) {
		return BindingBuilder.bind( scoringQueue ).to( scoringExchange ).with( SCORING_ROUTING_KEY );
	}
	
	@Bean
	public MessageConverter jsonMessageConverter() {
		return new JacksonJsonMessageConverter();
	}
}
