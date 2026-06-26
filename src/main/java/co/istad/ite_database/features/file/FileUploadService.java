package co.istad.ite_database.features.file;

import co.istad.ite_database.features.file.dto.FileUploadResponse;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FileUploadService {

    Page<FileUploadResponse> findAll( int pageNumber,int pageSize);

    FileUploadResponse findByName(String name);

    FileUploadResponse upload(MultipartFile file);
//    List<FileUploadResponse> uploadMultiple(MultipartFile[] files);
    List<FileUploadResponse> uploadMultiple(List<MultipartFile> files);
    void deleteByName(String name);
}
//MultipartFile is spcail file path for user upload file and spport every file