package com.bank;

import java.io.*;

public class FileHandlingDemo {

    public static void main(String[] args) throws IOException {

        // Writing using BufferedWriter
        BufferedWriter writer =
                new BufferedWriter(new FileWriter("data.txt"));

        writer.write("Hello Java");
        writer.newLine();
        writer.write("File Handling");

        writer.close();

        // Reading using BufferedReader
        BufferedReader reader =
                new BufferedReader(new FileReader("data.txt"));

        String line;

        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }

        reader.close();
    }
}