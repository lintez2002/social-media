package com.example.socialMedia.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;

@Configuration
public class MetricsConfiguration {

	@Bean
	Counter apiCounter(MeterRegistry registry) {
		return Counter.builder("api.request.total").description("Total Requests").register(registry);
	}

}
