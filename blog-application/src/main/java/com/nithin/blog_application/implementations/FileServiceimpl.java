package com.nithin.blog_application.implementations;

import com.nithin.blog_application.services.FileService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;


@Service
public class FileServiceimpl  implements FileService {

    @Override
    public String uploadImage(String path, MultipartFile file) throws IOException {

            String fileName = file.getOriginalFilename();

            String uuid = UUID.randomUUID().toString();
            String fileExtension = uuid + fileName.substring(fileName.lastIndexOf("."));

            // full path
            String filePath = path + File.separator + fileExtension;

            // create folder if not created
            File f = new File(path);
            if (!f.exists()) {
                f.mkdir();
            }
            // upload
            Files.copy(file.getInputStream() , Paths.get(filePath));

            return fileExtension;
        }


        public InputStream getResource(String path, String fileName) throws IOException {
            String fullPath = path + File.separator + fileName;
            InputStream is = Files.newInputStream(Paths.get(fullPath));
            return is;
        }
    }
