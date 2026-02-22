package org.example.processor;

import org.example.parser.ArgumentParser;
import org.example.stats.FloatStats;
import org.example.stats.IntegerStats;
import org.example.stats.StringStats;
import org.example.writer.FileWriterManager;

import java.io.*;
import java.math.BigDecimal;
import java.math.BigInteger;

public class LineProcessor {
    ArgumentParser argumentParser;
    FloatStats floatStats = new FloatStats();
    IntegerStats integerStats = new IntegerStats();
    StringStats stringStats = new StringStats();
    FileWriterManager fileWriterManager;
    public LineProcessor(ArgumentParser argumentParser){
        this.argumentParser = argumentParser;
        this.fileWriterManager = new FileWriterManager(argumentParser);
    }
    public void filter() {

        for (String filePath : argumentParser.getInputFiles()) {
            File file = new File(filePath);
            if (!file.exists()) {
                System.err.println("Файл не найден: " + filePath);
                continue;
            }

            if (!file.isFile()) {
                System.err.println("Это не файл: " + filePath);
                continue;
            }
            try (BufferedReader reader =
                         new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    detectType(line);
                }
            } catch (IOException e) {
                System.err.println("Ошибка чтения файла: "
                        + filePath + " : " + e.getMessage());
            }
        }

        printStats();
        fileWriterManager.closeAll();
    }
    private void printStats() {

        if (argumentParser.isFullStats()) {
            if (integerStats.getCount() > 0)
                System.out.println(integerStats.getFullStatistics());
            if (floatStats.getCount() > 0)
                System.out.println(floatStats.getFullStatistics());
            if (stringStats.getCount() > 0)
                System.out.println(stringStats.getFullStatistics());

        } else if (argumentParser.isShortStats()) {
            if (integerStats.getCount() > 0)
                System.out.println(integerStats.getShortStatistics());
            if (floatStats.getCount() > 0)
                System.out.println(floatStats.getShortStatistics());
            if (stringStats.getCount() > 0)
                System.out.println(stringStats.getShortStatistics());
        }
    }
    public void detectType(String line) {
        if (line.trim().isEmpty())
            return;

        try {
            BigInteger value = new BigInteger(line);

            if (argumentParser.isFullStats())
                integerStats.countFull(value);
            else if (argumentParser.isShortStats())
                integerStats.countShort();

            fileWriterManager.addInteger(value.toString());
            return;
        } catch (NumberFormatException ignored) {}

        try {
            BigDecimal value = new BigDecimal(line);

            if (argumentParser.isFullStats())
                floatStats.countFull(value);
            else if (argumentParser.isShortStats())
                floatStats.countShort();

            fileWriterManager.addFloat(value.toString());
            return;
        } catch (NumberFormatException ignored) {}

        if (argumentParser.isFullStats())
            stringStats.countingFullStatistics(line);
        else if (argumentParser.isShortStats())
            stringStats.countingShortStatistics();

        fileWriterManager.addString(line);
    }
}

