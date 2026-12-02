package co.sena.adso.asesor.dto;

import java.math.BigDecimal;

public record Nota(
        BigDecimal valor,
        BigDecimal peso
) {}