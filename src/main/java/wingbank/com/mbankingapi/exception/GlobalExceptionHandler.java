package wingbank.com.mbankingapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.Date;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UserExceptions.class)
    public ResponseEntity<ApiErrorException> handleUserNotFound(UserExceptions exception) {
        ApiErrorException apiErrorResponse
                = ApiErrorException.builder()
                .status(HttpStatus.NOT_FOUND.toString())
                .timeStamp(Date.from(Instant.now()))
                .errorMessage(exception.getMessage())
                .build();
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(apiErrorResponse);
    }
    @ExceptionHandler(AccountExceptions.class)
    public ResponseEntity<ApiErrorException> handleAccountNotFound(AccountExceptions exception) {
        ApiErrorException apiErrorResponse
                = ApiErrorException.builder()
                .status(HttpStatus.NOT_FOUND.toString())
                .timeStamp(Date.from(Instant.now()))
                .errorMessage(exception.getMessage())
                .build();
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(apiErrorResponse);
    }
    @ExceptionHandler(TransactionExceptions.class)
    public ResponseEntity<ApiErrorException> handleTransactionNotFound(TransactionExceptions exception) {
        ApiErrorException apiErrorResponse
                = ApiErrorException.builder()
                .status(HttpStatus.NOT_FOUND.toString())
                .timeStamp(Date.from(Instant.now()))
                .errorMessage(exception.getMessage())
                .build();
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(apiErrorResponse);
    }
    @ExceptionHandler(UserAccountExceptions.class)
    public ResponseEntity<ApiErrorException> handleUserAccountNotFound(UserAccountExceptions exception) {
        ApiErrorException apiErrorResponse
                = ApiErrorException.builder()
                .status(HttpStatus.NOT_FOUND.toString())
                .timeStamp(Date.from(Instant.now()))
                .errorMessage(exception.getMessage())
                .build();
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(apiErrorResponse);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorException> validateHandling(
            MethodArgumentNotValidException exception) {
        ApiErrorException apiErrorResponse
                = ApiErrorException.builder()
                .status(exception.getStatusCode().toString())
                .timeStamp(Date.from(Instant.now()))
                .errorMessage(exception.getFieldError().getDefaultMessage())
                .build();
        return ResponseEntity.badRequest().body(apiErrorResponse);
    }
    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<ApiErrorException> handleAnyError(RuntimeException exception) {
        ApiErrorException apiErrorResponse
                = ApiErrorException.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR.toString())
                .timeStamp(Date.from(Instant.now()))
                .errorMessage(exception.getMessage())
                .build();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(apiErrorResponse);
    }
}
