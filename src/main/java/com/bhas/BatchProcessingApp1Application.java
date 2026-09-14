package com.bhas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BatchProcessingApp1Application 
{

	public static void main(String[] args) 
	{
		SpringApplication.run(BatchProcessingApp1Application.class, args);
		System.out.println("\n First SpringBoot application using Gradle build tool \n");
	}

}
