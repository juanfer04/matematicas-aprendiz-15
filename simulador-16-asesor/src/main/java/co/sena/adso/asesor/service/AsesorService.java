package co.sena.adso.asesor.service;

import co.sena.adso.asesor.dto.*;
import co.sena.adso.asesor.exception.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

import java.math.BigDecimal;

@Service
public class AsesorService {

    private final RestClient restClient;

    public AsesorService(RestClient restClient) {
        this.restClient = restClient;
    }

    public AsesorResponse simular(AsesorRequest datos) {

        if (datos == null || datos.notas() == null) {
            throw new SolicitudInvalidaException(
                    "La lista de notas es obligatoria");
        }

        BigDecimal totalPesos = BigDecimal.ZERO;

        for (Nota nota : datos.notas()) {

            if (nota == null || nota.peso() == null
                    || nota.valor() == null) {
                throw new SolicitudInvalidaException(
                        "Cada nota debe tener valor y peso");
            }

            totalPesos = totalPesos.add(nota.peso());
        }

        BigDecimal meta = datos.meta() == null
                ? new BigDecimal("3.0")
                : datos.meta();

        try {

            if (totalPesos.compareTo(new BigDecimal("100")) < 0) {

                NotaNecesariaResponse respuesta = restClient.post()
                        .uri("/api/ponderado/nota-necesaria")
                        .body(new AsesorRequest(datos.notas(), meta))
                        .retrieve()
                        .body(NotaNecesariaResponse.class);

                if (respuesta == null
                        || respuesta.notaNecesaria() == null
                        || respuesta.posible() == null) {
                    throw new ProveedorNoDisponibleException(
                            "Respuesta incorrecta del proveedor");
                }

                return new AsesorResponse(
                        "EN_CURSO",
                        null,
                        respuesta.notaNecesaria(),
                        respuesta.posible());
            }

            PromedioResponse respuesta = restClient.post()
                    .uri("/api/ponderado/promedio")
                    .body(new PromedioRequest(datos.notas()))
                    .retrieve()
                    .body(PromedioResponse.class);

            if (respuesta == null || respuesta.promedio() == null) {
                throw new ProveedorNoDisponibleException(
                        "Respuesta incorrecta del proveedor");
            }

            String estado = respuesta.promedio().compareTo(meta) >= 0
                    ? "APROBADO"
                    : "REPROBADO";

            return new AsesorResponse(
                    estado,
                    respuesta.promedio(),
                    null,
                    null);

        } catch (RestClientResponseException ex) {

            if (ex.getStatusCode().value() == 400) {

                ErrorResponse error = null;

                try {
                    error = ex.getResponseBodyAs(ErrorResponse.class);
                } catch (RuntimeException ignorado) {
                    // El proveedor no envio un error valido
                }

                String mensaje = error != null && error.mensaje() != null
                        ? error.mensaje()
                        : "El proveedor rechazo los datos";

                throw new DatosRechazadosException(mensaje);
            }

            throw new ProveedorNoDisponibleException(
                    "El servicio de matematicas no respondio correctamente");

        } catch (RestClientException ex) {

            throw new ProveedorNoDisponibleException(
                    "El servicio de matematicas no respondio");
        }
    }
}