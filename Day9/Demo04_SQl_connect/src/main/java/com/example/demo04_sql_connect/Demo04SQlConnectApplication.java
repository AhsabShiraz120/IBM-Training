package com.example.demo04_sql_connect;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Demo04SQlConnectApplication {

    public static void main(String[] args) throws SQLException, ClassNotFoundException {

        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        // Retrieve bean
        CustomerDAO customerDAO = context.getBean("customerDAO", CustomerDAO.class);

        // Call method to fetch cust records
//        customerDAO.selectAllRows();
    }

}
