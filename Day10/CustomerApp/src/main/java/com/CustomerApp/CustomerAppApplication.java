package com.CustomerApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.CustomerApp.Customer;
import com.CustomerApp.CustomerRepository;

@SpringBootApplication
public class CustomerAppApplication implements CommandLineRunner {

	@Autowired
	private CustomerRepository customerRepository;

	public static void main(String[] args) {
		SpringApplication.run(CustomerAppApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Customer customer = new Customer();
		customer.setId(101);
		customer.setAccountType("Savings");

		customerRepository.save(customer);

		System.out.println("Customer Saved Successfully");
	}
}