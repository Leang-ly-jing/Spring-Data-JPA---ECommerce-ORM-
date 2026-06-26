package co.istad.ite_database.features.file;

import co.istad.ite_database.features.file.dto.FileUploadResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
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
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FileUploadServiceImpl implements FileUploadService {

    private final FileUploadRepository fileUploadRepository;
    private final FileUploadMapper fileUploadMapper;
    @Value("${file.storage-location}")
    String storageLocation;


    @Override
    public FileUploadResponse findByName(String name) {
        return fileUploadRepository.findByName(name)
                .map(fileUploadMapper::mapFileUploadToFileUploadResponse)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "File Not Found"));

    }

    @Override
    public Page<FileUploadResponse> findAll( int pageNumber, int pageSize) {
        Sort sortById = Sort.by(Sort.Direction.DESC, "id");
        PageRequest pageRequest = PageRequest.of(pageNumber,pageSize,sortById);
        Page<FileUpload> fileUploads = fileUploadRepository.findAll(pageRequest);
        return fileUploads.map(fileUploadMapper::mapFileUploadToFileUploadResponse);
    }

    @Override
    public void deleteByName(String name){
        FileUpload fileUpload = fileUploadRepository.findByName(name)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "File has been not Found"));

        fileUploadRepository.delete(fileUpload);

        //delete
        Path path = Paths.get(storageLocation + fileUpload
                .getName() + "." + fileUpload.getExtension());

        try {
            boolean isExisted = Files.deleteIfExists(path);
            if (!isExisted){
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "File has been not found");
            }
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "File has been failed to delete.");
        }



    }

    @Override
    public List<FileUploadResponse> uploadMultiple(List<MultipartFile> files) {
        return files.stream()
                .map(this::saveFile)
                .collect(Collectors.toList());
    }



    @Override
    public FileUploadResponse upload(MultipartFile file) {

       return saveFile(file);
    }

    private FileUploadResponse saveFile(MultipartFile file){
        String name = UUID.randomUUID().toString();

        //get extension
        String ext = file.getOriginalFilename()
                .substring(file.getOriginalFilename().lastIndexOf(".") + 1);

//        name += "." + ext;
        //get absolute path
        Path path = Paths.get(storageLocation + name + "." + ext);

        try {
            Files.copy(file.getInputStream(), path);
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "File upload has been failed");
        }

        //save in db
        FileUpload fileUpload = new FileUpload();
        fileUpload.setName(name);
        fileUpload.setExtension(ext);
        fileUpload.setCaption("ISTAD IMAGE");
        fileUpload.setSize(file.getSize());
        fileUpload.setMediaType(file.getContentType());
        fileUploadRepository.save(fileUpload);


        return fileUploadMapper.mapFileUploadToFileUploadResponse(fileUpload);
    }

}
