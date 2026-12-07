package net.zoungrana.beneficiaryservice.api;

import org.axonframework.commandhandling.CommandExecutionException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class BeneficiaryExceptionHandler {
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiError> handleValidation(IllegalArgumentException exception) {
        return ResponseEntity.badRequest().body(new ApiError(exception.getMessage()));
    }

    @ExceptionHandler(CommandExecutionException.class)
    public ResponseEntity<ApiError> handleCommandFailure(CommandExecutionException exception) {
        Throwable cause = exception.getCause();
        if (cause instanceof IllegalArgumentException validationError) {
            return ResponseEntity.badRequest().body(new ApiError(validationError.getMessage()));
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiError("La commande du bénéficiaire n'a pas pu être traitée."));
    }
}
