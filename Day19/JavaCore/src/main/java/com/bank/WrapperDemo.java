package com.bank;
import java.io.*;
public class WrapperDemo {
    public static void main(String[] args) {
        // Autoboxing
        int primitive = 10;
        Integer wrapper = primitive;

        // Unboxing
        Integer obj = 25;
        int value = obj;

        System.out.println("Wrapper: " + wrapper);
        System.out.println("Unboxed value: " + value);


    }
}
