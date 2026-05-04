package org.example.btkt.util;

import org.springframework.web.multipart.MultipartFile;

import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class FileUpLoadUtil {
    public static String saveFile(MultipartFile file) throws Exception{
        if(file.isEmpty()){
            return null;
        }
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Path path = FileSystems.getDefault().getPath("src/main/resource/static/uploads", fileName);
        if(!Files.exists(path)){
            Files.createDirectories(path);
        }
        Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
        return fileName;
    }
}
