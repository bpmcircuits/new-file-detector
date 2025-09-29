package com.bpm.newfiledetector.service;

import com.bpm.newfiledetector.dto.FileContentDTO;
import org.springframework.integration.support.MessageBuilder;
import org.springframework.messaging.MessageChannel;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileNotFoundException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

@Service
public class FileDetectorFlowService {

    private final MessageChannel filesInChannel;

    public FileDetectorFlowService(MessageChannel filesInChannel) {
        this.filesInChannel = filesInChannel;
    }

    public void processFiles() {
        File folder = new File("data/input");
        if (!folder.isDirectory()) {
            return;
        }
        String[] fileNames = folder.list((dir, name) -> new File(dir, name).isFile());
        if (fileNames == null) {
            return;
        }
        List<String> files = Arrays.stream(fileNames)
                .sorted()
                .toList();
        if (!files.isEmpty()) {
            filesInChannel.send(MessageBuilder.withPayload(files).build());
        }
    }

    public FileContentDTO readFileContent(String fileName) {
        Path baseDir = Paths.get("data", "output").toAbsolutePath().normalize();
        Path resolved = baseDir.resolve(fileName).normalize();

        if (!resolved.startsWith(baseDir)) {
            throw new IllegalArgumentException("Invalid file path.");
        }
        if (!Files.exists(resolved) || !Files.isRegularFile(resolved) || !Files.isReadable(resolved)) {
            throw new IllegalStateException("The file does not exist or is not readable.");
        }

        List<String> fileNameList = readLinesFromFile(resolved.toFile());
        return new FileContentDTO(resolved.getFileName().toString(), fileNameList);
    }

    private List<String> readLinesFromFile(File file) {
        List<String> fileNameList = new ArrayList<>();
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                fileNameList.add(scanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            throw new IllegalStateException("Error reading file.", e);
        }
        return fileNameList;
    }

}
