package com.bank;

import java.util.ArrayList;

public class GenericDemo {

    public static void main(String[] args) {

        // Generic collection for Integer
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        System.out.println(numbers);


        // Generic collection for String
        ArrayList<String> names = new ArrayList<>();

        names.add("Amit");
        names.add("Rahul");

        System.out.println(names);
    }
}