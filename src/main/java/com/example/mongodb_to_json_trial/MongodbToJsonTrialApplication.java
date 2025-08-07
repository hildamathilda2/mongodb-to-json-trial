package com.example.mongodb_to_json_trial;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableMongoRepositories(basePackages = "com.example.mongodb_to_json_trial.repository")
public class MongodbToJsonTrialApplication {

	public static void main(String[] args) {
		SpringApplication.run(MongodbToJsonTrialApplication.class, args);
	}

}
