package cz.ivosahlik.modulith.exception;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.modulith.test.ApplicationModuleTest;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@ApplicationModuleTest
class ExceptionIntegrationTest {

    @Autowired
    private GlobalExceptionHandler exceptionHandler;

    @Test
    void testModulithExceptionHandling() {
        String errorMessage = "Test error message";
        ModulithException exception = new ModulithException(errorMessage);

        ResponseEntity<Response> response = exceptionHandler.handleModulithException(exception);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().message()).isEqualTo(errorMessage);
        assertThat(response.getBody().status()).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @Test
    void testRuntimeExceptionHandling() {
        String errorMessage = "Runtime error message";
        RuntimeException exception = new RuntimeException(errorMessage);

        ResponseEntity<Response> response = exceptionHandler.handleModulithException(exception);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().message()).isEqualTo(errorMessage);
        assertThat(response.getBody().status()).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @Test
    void testMethodArgumentNotValidExceptionHandling() throws NoSuchMethodException {
        FieldError fieldError1 = new FieldError("testObject", "field1", "Error 1");
        FieldError fieldError2 = new FieldError("testObject", "field2", "Error 2");

        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "testObject");
        bindingResult.addError(fieldError1);
        bindingResult.addError(fieldError2);

        MethodArgumentNotValidException exception = new MethodArgumentNotValidException(
                null, bindingResult);

        ResponseEntity<Map<String, List<String>>> response = exceptionHandler.handleMethodArgumentNotValid(exception);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().containsKey("errors")).isTrue();

        List<String> errors = response.getBody().get("errors");
        assertThat(errors).hasSize(2);
        assertThat(errors).contains("Error 1", "Error 2");
    }
}
