package com.bpm.newfiledetector;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FileDetectorTransformer {

    public String readFileNames(List<String> fileNames) {
        if (fileNames == null || fileNames.isEmpty()) {
            return "";
        }
        return fileNames.stream()
                .sorted()
                .collect(Collectors.joining(System.lineSeparator()));
    }
}
