package org.example;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    static void main() throws IOException {
        File file = new File("C:\\Users\\Elite X2\\Downloads\\data.txt");

        if (!file.exists()) {
            file.createNewFile();
            System.out.println("Создан новый файл: " + file.getName());
        }else {
            System.out.println("Файл существует: " + file.getName());
        }

        System.out.println("Существует: " + file.exists());
        System.out.println("Имя файла: " + file.getName());
        System.out.println("Абсолютный путь: " + file.getAbsolutePath());
        FileWriter writer = new FileWriter(file, true);
        writer.write("1 Строка\n");
        writer.write("2 Строка\n");
        writer.write("3 Строка\n");
        writer.write("4 Строка\n");
        writer.write("5 Строка\n");

        writer.close();
    }
}
