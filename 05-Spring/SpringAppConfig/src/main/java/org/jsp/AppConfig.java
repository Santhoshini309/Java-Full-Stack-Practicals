package org.jsp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
	@Bean
	public Marker marker() {
		Marker marker = new Marker();
		marker.setBrandName("DOMS");
		marker.setId(101);
		return marker;

	}

}
