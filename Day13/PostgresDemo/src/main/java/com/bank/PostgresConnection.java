package com.bank;

import java.sql.Connection;
import java.sql.DriverManager;

public class PostgresConnection {

    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/bankdb";
        String username = "postgres";
        String password = "shiraz";  

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Connected to PostgreSQL Successfully!");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}