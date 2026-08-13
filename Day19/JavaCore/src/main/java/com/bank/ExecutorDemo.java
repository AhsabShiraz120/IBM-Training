package com.bank;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorDemo {

    public static void main(String[] args) {

        ExecutorService service =
                Executors.newFixedThreadPool(2);

        service.execute(() -> {
            System.out.println("Task 1");
        });

        service.execute(() -> {
            System.out.println("Task 2");
        });

        service.shutdown();
    }
}