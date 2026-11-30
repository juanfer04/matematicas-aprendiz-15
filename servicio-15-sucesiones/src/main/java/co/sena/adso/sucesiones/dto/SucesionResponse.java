package co.sena.adso.sucesiones.dto;

import java.math.BigDecimal;

public record SucesionResponse(
        BigDecimal termino,
        BigDecimal suma
) {
}