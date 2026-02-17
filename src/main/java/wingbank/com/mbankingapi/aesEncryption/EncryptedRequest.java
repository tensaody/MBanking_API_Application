package wingbank.com.mbankingapi.aesEncryption;

import lombok.Data;

@Data
public class EncryptedRequest {
    private String  data;
    private Boolean encrypted;
}
