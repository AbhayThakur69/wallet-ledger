package com.Abhay.wallet_ledger.Exception;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.Abhay.wallet_ledger.ResponseDTO.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
//1	404 not found
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException ex) {
		ErrorResponse error = new ErrorResponse(
				Instant.now(),
				HttpStatus.NOT_FOUND.value(),
				HttpStatus.NOT_FOUND.getReasonPhrase(),
				ex.getMessage()
				);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}
	
// 2. 400 Bad Request(Insufficient balance)
	@ExceptionHandler(InsufficientBalanceException.class)
	public ResponseEntity<ErrorResponse> handleInsufficientBalance(InsufficientBalanceException ex) {
		ErrorResponse error = new ErrorResponse(
				Instant.now(),
				HttpStatus.BAD_REQUEST.value(),
				HttpStatus.BAD_REQUEST.getReasonPhrase(),
				ex.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}
	
//	3. 409 Conflict  (Duplicate transaction / Idempotency Key
	@ExceptionHandler(DuplicateTransactionException.class) 
	public ResponseEntity<ErrorResponse> handleDuplicateTransaction(DuplicateTransactionException ex) {
		ErrorResponse error = new ErrorResponse(
				Instant.now(),
				HttpStatus.CONFLICT.value(),
				HttpStatus.CONFLICT.getReasonPhrase(),
				ex.getMessage()
				);
		return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
	}
	
	
	
//	4.   400 Bad Request(Validation errors like @NotBlank)
	@ExceptionHandler(MethodArgumentNotValidException.class) 
		public ResponseEntity<ErrorResponse> handleValidationErrors(MethodArgumentNotValidException ex) {
			Map<String, String> fieldErrors = new HashMap<>();
			for (FieldError err : ex.getBindingResult().getFieldErrors()) {
				fieldErrors.put(err.getField(), err.getDefaultMessage());
			}
			ErrorResponse error = new ErrorResponse(
					Instant.now(),
		            HttpStatus.BAD_REQUEST.value(),
		            HttpStatus.BAD_REQUEST.getReasonPhrase(),
		            fieldErrors.toString()
	        );
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);

		}
	
	
	
	
    // 5. 500 Internal Server Error (Fallback)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        ErrorResponse error = new ErrorResponse(
                Instant.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                "An unexpected error occurred."
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
    
//    6.
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgument(IllegalArgumentException ex) {
        ErrorResponse error = new ErrorResponse(
        		Instant.now(),
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.getReasonPhrase(),
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }


}



















