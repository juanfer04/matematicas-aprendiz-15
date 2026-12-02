package co.sena.adso.asesor.dto;

import java.util.List;

public record PromedioRequest(
        List<Nota> notas
) {}