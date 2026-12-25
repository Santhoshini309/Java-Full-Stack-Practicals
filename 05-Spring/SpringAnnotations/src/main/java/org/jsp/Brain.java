package org.jsp;

import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Service
public class Brain {
	@PostConstruct
	public void start() {
		System.out.println("Started");
	}

	@PreDestroy
	public void stop() {
		System.out.println("Stopped");
	}

}
