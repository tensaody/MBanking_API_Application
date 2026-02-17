package wingbank.com.mbankingapi.aesEncryption;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;
import wingbank.com.mbankingapi.annotation.EncryptResponse;
import wingbank.com.mbankingapi.util.EncryptionUtil;

import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ExampleController {

    private final EncryptionUtil aesService;
    private final ObjectMapper objectMapper;

    /**
     * POST /api/encrypt
     * Body: any JSON object
     *
     * Returns: { "data": "<base64-aes>", "encrypted": true }
     */
    @EncryptResponse
    @PostMapping("/encrypt")
    public ResponseEntity<?> encryptData(@RequestBody Map<String, Object> body) {
        // aspect will intercept the return value and wrap it
        return ResponseEntity.ok(body);
    }

    /**
     * POST /api/manual-decrypt
     * Body: { "data": "...", "encrypted": true }
     *
     * Shows how to call the service directly without AOP.
     */
    @PostMapping("/manual-decrypt")
    public ResponseEntity<?> manualDecrypt(@RequestBody EncryptedRequest request) throws Exception {
        if (Boolean.TRUE.equals(request.getEncrypted())) {
            String plainText = aesService.decrypt(request.getData());
            Object parsed    = objectMapper.readValue(plainText, Object.class);
            return ResponseEntity.ok(parsed);
        }
        return ResponseEntity.badRequest().body("Not encrypted");
    }
}
