package com.bit.employee_h2;

import org.hibernate.annotations.processing.Exclude;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmployeeH2Application {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeH2Application.class, args);
        System.out.println("Hii");
	}

}
