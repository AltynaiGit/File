package org.example;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        File file = new File("C:\\Users\\Elite X2\\Downloads\\TextDocument.txt");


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
        writer.write("Hello, Java!\n");
        writer.write("Работа с rryhryhфайлами.\n");
        writer.close();
    }
}
