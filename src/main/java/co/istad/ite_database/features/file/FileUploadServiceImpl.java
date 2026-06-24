package co.istad.ite_database.features.file;

import co.istad.ite_database.features.file.dto.FileUploadResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FileUploadServiceImpl implements FileUploadService {
    @Value("${file.storage-location}")
    String storageLocation;
    @Value("${file.base-uri}")
    String baseUri;

    @Override
    public void deleteByName(String name){
        Path path = Paths.get(storageLocation + name);
        try {
            Files.deleteIfExists(path);
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "This Path is not have!!");
        }
    }



    @Override
    public List<FileUploadResponse> uploadMultiple(MultipartFile[] files) {
        List<FileUploadResponse> fileUploadResponses = new ArrayList<>();

        for (MultipartFile file : files){
            fileUploadResponses.add(upload(file));
        }
        return fileUploadResponses;
    }


    @Override
    public FileUploadResponse upload(MultipartFile file) {

        String name = UUID.randomUUID().toString();

        //get extension
        String ext = file.getOriginalFilename()
                .substring(file.getOriginalFilename().lastIndexOf(".") + 1);

        name += "." + ext;
        //get absolute path
        Path path = Paths.get(storageLocation + name);

        try {
            Files.copy(file.getInputStream(), path);
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "File upload has been failed");
        }


        return FileUploadResponse.builder()
                .name(name)
                .size(file.getSize())
                .mediaType(file.getContentType())
                .uri(baseUri + name)
                .build();
    }

}
