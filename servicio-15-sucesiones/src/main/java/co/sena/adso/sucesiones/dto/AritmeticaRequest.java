package co.sena.adso.sucesiones.dto;

import java.math.BigDecimal;

public record AritmeticaRequest(
        BigDecimal primero,
        BigDecimal diferencia,
        Long n
) {
}