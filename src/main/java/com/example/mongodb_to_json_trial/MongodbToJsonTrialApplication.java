package com.example.mongodb_to_json_trial;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableMongoRepositories(basePackages = "com.example.mongodb_to_json_trial.repository")
@ComponentScan(basePackages = "com.example.mongodb_to_json_trial")
public class MongodbToJsonTrialApplication {

	public static void main(String[] args) {
		SpringApplication.run(MongodbToJsonTrialApplication.class, args);
	}

}
