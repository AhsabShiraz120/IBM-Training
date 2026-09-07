package com.security.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Step 2 – Main entry point.
 *
 * WHY: @SpringBootApplication is a shortcut for:
 *   @Configuration + @EnableAutoConfiguration + @ComponentScan
 * Spring Boot auto-configures Security, JPA, and the embedded Tomcat
 * server so we need zero XML.
 */
@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
