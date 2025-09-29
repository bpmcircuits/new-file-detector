package com.bpm.newfiledetector.dto;

import java.util.List;

public record FileContentDTO(String fileName, List<String> fileNameList) {
}
