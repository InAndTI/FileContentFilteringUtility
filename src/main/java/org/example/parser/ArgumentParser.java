package org.example.parser;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public class ArgumentParser {
    private boolean appendMode = false;
    private boolean shortStats = false;
    private boolean fullStats = false;
    private String outputPath = "";
    private String filePrefix = "";
    private List<String> inputFiles = new ArrayList<>();
    public ArgumentParser(String[] args){
        int i = 0;
        while (i<args.length){
            switch (args[i]){
                case ("-a"):
                    appendMode = true;
                    break;
                case ("-s"):
                    shortStats = true;
                    break;
                case ("-f"):
                    fullStats = true;
                    break;
                case ("-o"):
                    if (i + 1 >= args.length)
                        throw new IllegalArgumentException("После -o должен быть указан путь");
                    i++;
                    outputPath = args[i];
                    if (!outputPath.isEmpty() &&
                            !outputPath.endsWith(File.separator)) {

                        outputPath += File.separator;
                    }
                    break;
                case ("-p"):
                    if (i + 1 >= args.length)
                        throw new IllegalArgumentException("После -p должен быть указан префикс");
                    i++;
                    filePrefix = args[i];
                    break;
                default:
                    if (args[i].startsWith("-")) {

                        throw new IllegalArgumentException(
                                "Неизвестный аргумент: " + args[i]);
                    }

                    inputFiles.add(args[i]);
            }
            i++;
        }
        if (shortStats && fullStats) {

            throw new IllegalArgumentException(
                    "Нельзя использовать -s и -f одновременно");
        }

        if (inputFiles.isEmpty()) {

            throw new IllegalArgumentException(
                    "Не указаны входные файлы");
        }
    }
}
