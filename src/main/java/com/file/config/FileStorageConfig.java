package com.file.config;

import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class FileStorageConfig {
    public static final Path UPLOAD_DIR = Paths
            .get("uploads").toAbsolutePath().normalize();

    static {
    try{
        Files.createDirectories(UPLOAD_DIR);
    }
    catch(
    IOException exception) {
        exception.printStackTrace();
    }
}
}
