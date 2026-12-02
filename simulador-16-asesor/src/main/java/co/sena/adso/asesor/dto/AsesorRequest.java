package co.sena.adso.asesor.dto;

import java.math.BigDecimal;
import java.util.List;

public record AsesorRequest(
        List<Nota> notas,
        BigDecimal meta
) {}