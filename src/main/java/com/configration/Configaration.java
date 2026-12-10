package com.configration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;


@Configuration
@ComponentScan
public class Configaration {
	@Bean
	public JdbcTemplate getjdbcTemplate() {
		
		return new JdbcTemplate();
	}
	
	
	

}
