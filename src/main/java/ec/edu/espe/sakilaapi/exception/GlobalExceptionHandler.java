package ec.edu.espe.sakilaapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> handleRuntimeException(RuntimeException ex) {
        String mensaje = ex.getMessage();
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;

        if (mensaje != null) {
            if (mensaje.contains("no existe")) {
                status = HttpStatus.NOT_FOUND;
            } else if (mensaje.contains("no puede estar vacío") || mensaje.contains("vacío") || mensaje.contains("debe conservarse")) {
                status = HttpStatus.BAD_REQUEST;
            }
        }

        ErrorResponse errorResponse = new ErrorResponse(mensaje, status.value());
        return ResponseEntity.status(status).body(errorResponse);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneralException(Exception ex) {
        ErrorResponse errorResponse = new ErrorResponse("Error inesperado en el servidor: " + ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.value());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }
}
