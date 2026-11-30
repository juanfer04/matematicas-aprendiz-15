package co.sena.adso.sucesiones.service;

import co.sena.adso.sucesiones.dto.*;
import co.sena.adso.sucesiones.exception.FueraDeRangoException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class SucesionesService {

    private static final BigDecimal LIMITE =
            new BigDecimal("1000000");

    public SucesionResponse aritmetica(AritmeticaRequest datos) {

        if (datos.primero() == null ||
                datos.diferencia() == null ||
                datos.n() == null) {
            throw new IllegalArgumentException(
                    "Todos los campos son obligatorios");
        }

        validarRango(datos.primero(), LIMITE, "primero");
        validarRango(datos.diferencia(), LIMITE, "diferencia");
        validarN(datos.n(), 10000);

        BigDecimal n = BigDecimal.valueOf(datos.n());

        BigDecimal termino = datos.primero().add(
                n.subtract(BigDecimal.ONE)
                        .multiply(datos.diferencia()));

        BigDecimal suma = n.multiply(
                        datos.primero().add(termino))
                .divide(BigDecimal.valueOf(2));

        return new SucesionResponse(
                redondear(termino),
                redondear(suma));
    }

    public SucesionResponse geometrica(GeometricaRequest datos) {

        if (datos.primero() == null ||
                datos.razon() == null ||
                datos.n() == null) {
            throw new IllegalArgumentException(
                    "Todos los campos son obligatorios");
        }

        validarRango(datos.primero(), LIMITE, "primero");
        validarRango(datos.razon(), BigDecimal.TEN, "razon");
        validarN(datos.n(), 100);

        int n = datos.n().intValue();
        BigDecimal razon = datos.razon();

        BigDecimal termino = datos.primero()
                .multiply(razon.pow(n - 1));

        BigDecimal suma;

        if (razon.compareTo(BigDecimal.ONE) == 0) {
            suma = datos.primero()
                    .multiply(BigDecimal.valueOf(n));
        } else {
            suma = datos.primero()
                    .multiply(BigDecimal.ONE.subtract(razon.pow(n)))
                    .divide(BigDecimal.ONE.subtract(razon));
        }

        return new SucesionResponse(
                redondear(termino),
                redondear(suma));
    }

    private void validarRango(BigDecimal valor,
                              BigDecimal limite,
                              String campo) {

        if (valor.abs().compareTo(limite) > 0) {
            throw new FueraDeRangoException(
                    campo + " está fuera del rango permitido");
        }
    }

    private void validarN(long n, long maximo) {

        if (n < 1 || n > maximo) {
            throw new FueraDeRangoException(
                    "n debe estar entre 1 y " + maximo);
        }
    }

    private BigDecimal redondear(BigDecimal valor) {
        return valor.setScale(2, RoundingMode.HALF_UP);
    }
}