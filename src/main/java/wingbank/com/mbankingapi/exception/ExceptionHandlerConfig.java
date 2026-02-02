package wingbank.com.mbankingapi.exception;


import jdk.jshell.spi.ExecutionControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionHandlerConfig {
    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleForDataNotSubmitting(HttpMessageNotReadableException exception) {
        return "you missed the data submit!!!";
    }
    @ExceptionHandler(UserExceptions.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String userNotFoundException(UserExceptions exception) {
        return exception.getMessage();
    }
}
