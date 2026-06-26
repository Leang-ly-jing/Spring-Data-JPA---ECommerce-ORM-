package co.istad.ite_database.features.file;

import co.istad.ite_database.features.category.dto.CategoryResponse;
import co.istad.ite_database.features.file.dto.FileUploadResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/files")
public class FileUploadController {
    private final FileUploadService fileUploadService;
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public FileUploadResponse upload(@RequestPart MultipartFile file){
        return fileUploadService.upload(file);
    }

//    @ResponseStatus(HttpStatus.CREATED)
//    @PostMapping("/multiple")
//    public List<FileUploadResponse> uploadMultiple(@RequestPart MultipartFile[] files) {
//        return fileUploadService.uploadMultiple(files);
//    }
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/multiple")
    public List<FileUploadResponse> uploadMultiple(@RequestPart List<MultipartFile> files) {
        return fileUploadService.uploadMultiple(files);
    }

    @GetMapping
    public Page<FileUploadResponse> findAll(
            @RequestParam(required = false, defaultValue = "0") Integer pageNumber,
            @RequestParam(required = false, defaultValue = "25") Integer pageSize) {
        return fileUploadService.findAll(pageNumber, pageSize);
    }

    @GetMapping("/{name}")
    public FileUploadResponse findByName(@PathVariable String name) {
        return fileUploadService.findByName(name);
    }



    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{name}")
    public void deleteByName(@PathVariable String name){
        fileUploadService.deleteByName(name);
    }
}
