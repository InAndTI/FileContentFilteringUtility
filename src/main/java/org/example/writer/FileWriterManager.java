package org.example.writer;

import org.example.parser.ArgumentParser;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileWriterManager {
    private String integersFileName;
    private String floatsFileName;
    private String stringsFileName;
    private BufferedWriter integerWriter;
    private BufferedWriter floatWriter;
    private BufferedWriter stringWriter;
    private ArgumentParser argumentParser;
    public FileWriterManager(ArgumentParser argumentParser){
        this.argumentParser = argumentParser;
        String pathAndPrefix = argumentParser.getOutputPath()+argumentParser.getFilePrefix();
        integersFileName = pathAndPrefix +"integers.txt";
        floatsFileName = pathAndPrefix +"floats.txt";
        stringsFileName = pathAndPrefix +"strings.txt";
    }
    private BufferedWriter openFile(String filePath) throws IOException {
        File file = new File(filePath);
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            if (!parent.mkdirs()) {
                throw new IOException(
                        "Не удалось создать директорию: "
                                + parent);
            }
        }
        return new BufferedWriter(
                new FileWriter(file, argumentParser.isAppendMode()));
    }
    public void closeAll() {
        try {
            if (integerWriter != null)
                integerWriter.close();

            if (floatWriter != null)
                floatWriter.close();

            if (stringWriter != null)
                stringWriter.close();
        } catch (IOException e) {
            System.err.println("Ошибка закрытия: " + e.getMessage());
        }
    }

    public void addInteger(String value){
        try {
            if (integerWriter==null){
                integerWriter = openFile(integersFileName);
            }
            integerWriter.write(value);
            integerWriter.newLine();
        } catch (IOException e) {
            System.err.println("Ошибка записи integer: " + e.getMessage());
        }

    }
    public void addFloat(String value){
        try {
            if (floatWriter==null){
                floatWriter = openFile(floatsFileName);
            }
            floatWriter.write(value);
            floatWriter.newLine();
        } catch (IOException e) {
            System.err.println("Ошибка записи float: " + e.getMessage());
        }
    }
    public void addString(String value){
        try {
            if (stringWriter==null){
                stringWriter = openFile(stringsFileName);
            }
            stringWriter.write(value);
            stringWriter.newLine();
        } catch (IOException e) {
            System.err.println("Ошибка записи string: " + e.getMessage());
        }
    }

}
