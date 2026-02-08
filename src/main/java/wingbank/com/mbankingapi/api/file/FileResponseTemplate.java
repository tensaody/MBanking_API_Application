package wingbank.com.mbankingapi.api.file;


import lombok.Builder;

@Builder
public record FileResponseTemplate(
       String fileName,
       Long size,
       String type,
       String previewUrl,
       String downloadUrl
) {}
