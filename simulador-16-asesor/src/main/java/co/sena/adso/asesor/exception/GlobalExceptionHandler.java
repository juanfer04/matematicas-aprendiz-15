package co.sena.adso.asesor.exception;

import co.sena.adso.asesor.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(SolicitudInvalidaException.class)
    public ResponseEntity<ErrorResponse> solicitudInvalida(
            SolicitudInvalidaException ex) {

        return ResponseEntity.badRequest().body(
                new ErrorResponse(
                        "SOLICITUD_INVALIDA",
                        ex.getMessage()));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> jsonInvalido(
            HttpMessageNotReadableException ex) {

        return ResponseEntity.badRequest().body(
                new ErrorResponse(
                        "SOLICITUD_INVALIDA",
                        "Los datos enviados son incorrectos"));
    }

    @ExceptionHandler(DatosRechazadosException.class)
    public ResponseEntity<ErrorResponse> datosRechazados(
            DatosRechazadosException ex) {

        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY)
                .body(new ErrorResponse(
                        "DATOS_RECHAZADOS",
                        ex.getMessage()));
    }

    @ExceptionHandler(ProveedorNoDisponibleException.class)
    public ResponseEntity<ErrorResponse> proveedorNoDisponible(
            ProveedorNoDisponibleException ex) {

        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(new ErrorResponse(
                        "PROVEEDOR_NO_DISPONIBLE",
                        ex.getMessage()));
    }
}