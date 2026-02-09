package com.file.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

import static com.file.config.FileStorageConfig.UPLOAD_DIR;

@Service
public class FileService {

    public String saveFile(MultipartFile file)throws IOException {
        Path targetPath =UPLOAD_DIR.resolve(file.getOriginalFilename());
        InputStream in=file.getInputStream();
        Files.copy(in,targetPath);
        return "File uploaded: "+file.getOriginalFilename();
    }

    public Stream<Path> listFiles() throws IOException{
        return Files.list(UPLOAD_DIR);
    }

    public byte[] downloadFile(String fileName)throws IOException{
        Path filePath =UPLOAD_DIR.resolve(fileName);
        return Files.readAllBytes(filePath);
    }

    public String deleteFile(String fileName) throws IOException{
        Path filePath=UPLOAD_DIR.resolve(fileName);
        Files.deleteIfExists(filePath);
        return "File deleted successfully"+fileName;
    }

}
