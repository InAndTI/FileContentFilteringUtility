package org.example;

import org.example.parser.ArgumentParser;
import org.example.processor.LineProcessor;

public class Main {
    public static void main(String[] args) {
        try {
            ArgumentParser argumentParser = new ArgumentParser(args);
            LineProcessor lineProcessor = new LineProcessor(argumentParser);
            lineProcessor.filter();

        } catch (IllegalArgumentException e) {
            System.err.println("Ошибка аргументов: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Критическая ошибка: " + e.getMessage());
        }
    }

}