package co.istad.ite_database.features.file;

import co.istad.ite_database.features.file.dto.FileUploadResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FileUploadService {
    FileUploadResponse upload(MultipartFile file);
    List<FileUploadResponse> uploadMultiple(MultipartFile[] files);
    void deleteByName(String name);
}
//MultipartFile is spcail file path for user upload file and spport every file