package org.example;

import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        File file = new File("C:\\Users\\Elite X2\\Downloads\\numbers.txt");

        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line;

        while ((line = reader.readLine()) != null) {
            System.out.println(line);
            int number = Integer.parseInt(line.trim());
            System.out.println("Цифра: " + number);
        }
        reader.close();
    }
}
