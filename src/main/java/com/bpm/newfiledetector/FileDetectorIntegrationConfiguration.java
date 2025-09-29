package com.bpm.newfiledetector;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.dsl.IntegrationFlow;
import org.springframework.integration.file.FileReadingMessageSource;
import org.springframework.integration.file.FileWritingMessageHandler;
import org.springframework.messaging.MessageChannel;

import java.io.File;

@Configuration
public class FileDetectorIntegrationConfiguration {

    @Bean
    FileReadingMessageSource inputFileAdapter() {
        FileReadingMessageSource fileSource = new FileReadingMessageSource();
        fileSource.setDirectory(new File("data/input"));

        return fileSource;
    }

    @Bean
    FileWritingMessageHandler outputFileAdapter() {
        File directory = new File("data/output");
        FileWritingMessageHandler handler = new FileWritingMessageHandler(directory);
        handler.setAutoCreateDirectory(true);
        handler.setAppendNewLine(true);
        handler.setExpectReply(false);
        handler.setFileNameGenerator(message -> "detected-files.txt");

        return handler;
    }

    @Bean
    FileDetectorTransformer transformer() {
        return new FileDetectorTransformer();
    }

    @Bean
    MessageChannel filesInChannel() {
        return new DirectChannel();
    }

    @Bean
    IntegrationFlow fileIntegrationFlow(
            MessageChannel filesInChannel,
            FileWritingMessageHandler outputFileAdapter,
            FileDetectorTransformer transformer
    ) {
        return IntegrationFlow.from(filesInChannel)
                .transform(transformer, "readFileNames")
                .handle(outputFileAdapter)
                .get();
    }

}
