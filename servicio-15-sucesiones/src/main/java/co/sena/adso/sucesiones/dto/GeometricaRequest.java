package co.sena.adso.sucesiones.dto;

import java.math.BigDecimal;

public record GeometricaRequest(
        BigDecimal primero,
        BigDecimal razon,
        Long n
) {
}