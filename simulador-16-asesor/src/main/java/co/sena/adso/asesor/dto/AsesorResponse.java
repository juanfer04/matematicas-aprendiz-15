package co.sena.adso.asesor.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.math.BigDecimal;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record AsesorResponse(
        String estado,
        BigDecimal promedio,
        BigDecimal notaNecesaria,
        Boolean posible
) {}