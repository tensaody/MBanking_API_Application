package wingbank.com.mbankingapi.api.file;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface FileService {
    FileResponseTemplate uploadSingleFile (MultipartFile file);
    List<FileResponseTemplate> uploadMultipleFiles(List<MultipartFile> files);
    Boolean deleteFileByName (String fileName);
}
