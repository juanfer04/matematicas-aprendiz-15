package co.sena.adso.sucesiones.exception;

import co.sena.adso.sucesiones.dto.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(FueraDeRangoException.class)
    public ResponseEntity<ErrorResponse> fueraDeRango(
            FueraDeRangoException ex) {

        return ResponseEntity.badRequest().body(
                new ErrorResponse(
                        "FUERA_DE_RANGO",
                        ex.getMessage()));
    }

    @ExceptionHandler({
            IllegalArgumentException.class,
            HttpMessageNotReadableException.class
    })
    public ResponseEntity<ErrorResponse> solicitudInvalida(
            Exception ex) {

        return ResponseEntity.badRequest().body(
                new ErrorResponse(
                        "SOLICITUD_INVALIDA",
                        "Los datos enviados son inválidos o incompletos"));
    }
}