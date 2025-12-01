package toyproject.market.backend.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponseDto> handleBusinessException(BusinessException e) {
        ErrorResponseDto errorResponseDto = ErrorResponseDto.of(e.getErrorCode());
        return ResponseEntity
                .status(e.getErrorCode().getStatus()).body(errorResponseDto);

    }



}
