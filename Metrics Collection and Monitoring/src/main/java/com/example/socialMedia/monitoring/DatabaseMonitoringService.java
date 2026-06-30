package com.example.socialMedia.monitoring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

import com.example.socialMedia.repository.ConnectionDal;

import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;

@Component
public class DatabaseMonitoringService implements HealthIndicator {

	private final String DATABASE_NAME = "Social media";

	@Autowired
	ConnectionDal connectionDal;

	@Autowired
	private MeterRegistry meterRegistry;

	@Override
	public Health health() {
		Gauge.builder("database.health", this, service -> service.isDatabaseHealthy() ? 1 : 0).register(meterRegistry);
		if (isDatabaseHealthy())
			return Health.up().withDetail(DATABASE_NAME, "is up and running!").build();
		return Health.down().withDetail(DATABASE_NAME, "is down and not working!").build();
	}

	private boolean isDatabaseHealthy() {
		try {
			connectionDal.findById(1);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

}
