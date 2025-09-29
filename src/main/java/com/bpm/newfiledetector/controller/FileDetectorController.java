package com.bpm.newfiledetector.controller;

import com.bpm.newfiledetector.dto.FileContentDTO;
import com.bpm.newfiledetector.service.FileDetectorFlowService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FileDetectorController {

    private final FileDetectorFlowService fileDetectorFlowService;

    public FileDetectorController(FileDetectorFlowService fileDetectorFlowService) {
        this.fileDetectorFlowService = fileDetectorFlowService;
    }

    @GetMapping("/detector/run")
    public ResponseEntity<String> runFileDetectorFlow() {
        fileDetectorFlowService.processFiles();
        return ResponseEntity.ok("Flow executed successfully.");
    }

    @GetMapping("/detector/content")
    public ResponseEntity<FileContentDTO> getFileContent(@RequestParam(required = false) String fileName)
            throws IllegalArgumentException, IllegalStateException {
        try {
            return ResponseEntity.ok(fileDetectorFlowService.readFileContent(fileName));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }
}
