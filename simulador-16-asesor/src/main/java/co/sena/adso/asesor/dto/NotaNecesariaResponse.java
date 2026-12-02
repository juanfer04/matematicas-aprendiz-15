package co.sena.adso.asesor.dto;

import java.math.BigDecimal;

public record NotaNecesariaResponse(
        BigDecimal notaNecesaria,
        Boolean posible
) {}