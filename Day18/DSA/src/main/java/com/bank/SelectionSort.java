package com.bank;

import java.util.ArrayList;
import java.util.Collections;

public class SelectionSort {

    static void sorting(ArrayList<Integer> arr) {

        for (int i = 0; i < arr.size() - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < arr.size(); j++) {

                if (arr.get(j) < arr.get(minIndex)) {
                    minIndex = j;
                }
            }

            Collections.swap(arr, i, minIndex);
        }
    }

    public static void main(String[] args) {

        ArrayList<Integer> arr = new ArrayList<>();

        arr.add(5);
        arr.add(2);
        arr.add(8);
        arr.add(1);
        arr.add(3);

        sorting(arr);

        System.out.println(arr);
    }
}