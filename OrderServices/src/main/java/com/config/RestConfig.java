package com.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestConfig {

	/*
	 * @Bean
	 * 
	 * @LoadBalanced public RestTemplate template() { return new RestTemplate(); }
	 */

	@Bean
	@LoadBalanced
	public RestTemplate restTemplate() {

		/*
		 * This is Use For HttpComponentsClientHttpRequestFactory :-> does NOT support
		 * the PATCH HTTP method → so you get Invalid HTTP method: PATCH.
		 */
		HttpComponentsClientHttpRequestFactory requestFactory = new HttpComponentsClientHttpRequestFactory();
		return new RestTemplate(requestFactory);
	}
}
