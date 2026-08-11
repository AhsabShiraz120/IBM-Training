package com.bank;

public class BubbleSort {

    void sorting(int arr[], int n) {

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {

        int arr[] = {5, 2, 8, 1, 3};

        BubbleSort obj = new BubbleSort();

        obj.sorting(arr, arr.length);

        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}