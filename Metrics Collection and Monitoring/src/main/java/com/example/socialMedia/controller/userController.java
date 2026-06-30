package com.example.socialMedia.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.socialMedia.model.Connection;
import com.example.socialMedia.repository.ConnectionDal;
import com.example.socialMedia.service.ConnectionService;

import io.micrometer.core.annotation.Timed;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import jakarta.annotation.PostConstruct;

@RestController
@RequestMapping("/socailmedia")
public class UserController {

	Logger logger = LoggerFactory.getLogger(UserController.class);

	@Autowired
	ConnectionService connectionService;

	@Autowired
	ConnectionDal connectionDao;

	
	
	private Counter successCounter;
	private Counter failureCounter;

	@Autowired
	private MeterRegistry meterRegistry;

	private final Counter apiRequestCounter;

	public UserController(Counter apiRequestCounter) {
	    this.apiRequestCounter = apiRequestCounter;
	}
	
	@PostConstruct
	public void init() {
		successCounter = Counter.builder("api.success").description("Successful API Requests").register(meterRegistry);

		failureCounter = Counter.builder("api.failure").description("Failed API Requests").register(meterRegistry);
	}

	@GetMapping("/test")
	@Timed("test.api")
	public String test() {
		return "dev tools test success!";
	}

	@GetMapping("/test2")
	@Timed("test.api2")
	public String test2() {
		return "live reload test success!";
	}

	@GetMapping("/connections")
	@Timed(value = "getConnections.api", description = "Get Connections API")
	public List<Connection> getConnections() {
		logger.info("Starting to get connections!");
		logger.trace("Starting get connections: level = TRACE");
		apiRequestCounter.increment();
		successCounter.increment();
		List<Connection> responseConnections = connectionService.getConnections();

		logger.info("Response: " + responseConnections);
		return responseConnections;
	}

	@GetMapping("/connections/{company}")
	@Timed(value = "company.connections.time", description = "Company Connections API")
	public List<Connection> getConnectionsByCompany(@PathVariable String company) {
		List<Connection> reConnections = connectionService.getConnectionsByCompany(company);
		apiRequestCounter.increment();
		successCounter.increment();
		Counter.builder("company.request").tag("company", company).register(meterRegistry).increment();
		try {
			if (reConnections.isEmpty()) {
				failureCounter.increment();
				throw new Exception();
			}
		} catch (Exception e) {
			logger.error("Exception: Received an empty response!");
			failureCounter.increment();
		}
		return reConnections;
	}

	@PostMapping("/add")
	@Timed(value = "connection.add.time", description = "Add Connection API")
	public Connection addConnection(@RequestBody Connection connection) {
		apiRequestCounter.increment();
		successCounter.increment();
		return connectionService.addConnection(connection);
	}

}
