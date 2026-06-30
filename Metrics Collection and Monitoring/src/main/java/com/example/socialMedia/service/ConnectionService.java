package com.example.socialMedia.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.socialMedia.model.Connection;
import com.example.socialMedia.repository.ConnectionDal;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;

@Service
public class ConnectionService {

	Logger logger = LoggerFactory.getLogger(ConnectionService.class);

	@Autowired
	ConnectionDal connectionDal;

	@Autowired
	private MeterRegistry meterRegistry;

	public List<Connection> getConnections() {
		logger.trace("Starting connection service: level = TRACE");
		logger.info("Starting connection service: level = INFO");
		Timer timer = Timer.builder("database.query.time").register(meterRegistry);

		return timer.record(() -> connectionDal.findAll());
	}

	public List<Connection> getConnectionsByCompany(String company) {
		return connectionDal.findByCompany(company);
	}

	public Connection addConnection(Connection connection) {
		Counter.builder("database.insert").register(meterRegistry).increment();
		return connectionDal.save(connection);
	}

}
