package wingbank.com.mbankingapi.api.file;


import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import wingbank.com.mbankingapi.basic.BaseApi;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/files")
public class FileController {
    private final FileService fileService;
    @Value("${file.upload-location}")
    private String fileUploadLocation;

    @PostMapping("/upload")
    public BaseApi<?> uploadSingleFile(@RequestParam("file") MultipartFile multipartFile) {
        return BaseApi.builder()
                .isSuccess(true)
                .code(HttpStatus.OK.value())
                .message("upload single file successfully")
                .timestamp(LocalDateTime.now())
                .payload(fileService.uploadSingleFile(multipartFile))
                .build();
    }
    @PostMapping("/upload-multi")
    public BaseApi<?> uploadMultipleFiles
            (@RequestParam("files") List<MultipartFile> multipartFiles) {
        return BaseApi.builder()
                .isSuccess(true)
                .code(HttpStatus.OK.value())
                .message("upload multiple file successfully")
                .timestamp(LocalDateTime.now())
                .payload(fileService.uploadMultipleFiles(multipartFiles))
                .build();
    }
    @GetMapping("/{filename:.+}")
    public ResponseEntity<?> getDownloadFile
            (@PathVariable(name = "filename") String fileName){

        try{
            // logic to download file
            // find the file in the location
            Path path = Paths.get(fileUploadLocation).resolve(fileName);
            Resource resource = new UrlResource(path.toUri());
            return  ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType("application/octet-stream"))
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"" + resource.getFilename() + "\"")
                    .body(resource);
        }catch (Exception exception){
            throw new RuntimeException(exception.getMessage());
        }
    }
}
