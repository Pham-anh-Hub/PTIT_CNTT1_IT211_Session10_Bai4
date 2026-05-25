package session10_bai3.ptit_cntt1_it211_session10_bai3.exceptions;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import session10_bai3.ptit_cntt1_it211_session10_bai3.model.dto.ErrorResponse;

import java.util.stream.Collectors;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    // BUSINESS EXCEPTION -> 400
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusinessException(
            BusinessException ex
    ) {

        log.warn("Business exception: {}", ex.getMessage());

        ErrorResponse response = ErrorResponse.builder()
                .status(400)
                .errorCode(ex.getErrorCode())
                .message(ex.getMessage())
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    // VALIDATION -> 400
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
            MethodArgumentNotValidException ex
    ) {

        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining(", "));

        log.warn("Validation exception: {}", message);

        ErrorResponse response = ErrorResponse.builder()
                .status(400)
                .errorCode("VALIDATION_ERROR")
                .message(message)
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    // SYSTEM ERROR -> 500
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(
            Exception ex
    ) {

        // Có stacktrace trong log
        log.error("Internal server error", ex);

        ErrorResponse response = ErrorResponse.builder().status(500).message("Lỗi máy chủ nội bộ. Vui lòng liên hệ quản trị viên").build();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}