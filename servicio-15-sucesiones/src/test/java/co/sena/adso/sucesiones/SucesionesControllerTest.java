package co.sena.adso.sucesiones;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.http.MediaType;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.DeserializationFeature;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class SucesionesControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private final ObjectMapper mapper = new ObjectMapper();

    private void verificarResultado(
            String ruta, String datos,
            String termino, String suma) throws Exception {

        MvcResult resultado = mockMvc.perform(post(ruta)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(datos))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.APPLICATION_JSON))
                .andReturn();

        JsonNode json = mapper.reader()
                .with(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS)
                .readTree(resultado.getResponse().getContentAsString());

        assertEquals(2, json.size());
        assertTrue(json.get("termino").isNumber());
        assertTrue(json.get("suma").isNumber());

        assertEquals(0, new BigDecimal(termino)
                .compareTo(json.get("termino").decimalValue()));

        assertEquals(0, new BigDecimal(suma)
                .compareTo(json.get("suma").decimalValue()));
    }

    private void verificarError(
            String ruta, String datos, String codigo) throws Exception {

        mockMvc.perform(post(ruta)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(datos))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.codigo").value(codigo))
                .andExpect(jsonPath("$.mensaje").isString());
    }

    // Pruebas de sucesiones aritmeticas

    @Test
    void aritmeticaCorrecta() throws Exception {
        verificarResultado(
                "/api/sucesiones/aritmetica",
                "{\"primero\":50000,\"diferencia\":10000,\"n\":12}",
                "160000.00", "1260000.00");
    }

    @Test
    void aritmeticaLimiteMinimo() throws Exception {
        verificarResultado(
                "/api/sucesiones/aritmetica",
                "{\"primero\":50,\"diferencia\":10,\"n\":1}",
                "50.00", "50.00");
    }

    @Test
    void aritmeticaLimiteMaximo() throws Exception {
        verificarResultado(
                "/api/sucesiones/aritmetica",
                "{\"primero\":1000000,\"diferencia\":1000000,\"n\":10000}",
                "10000000000.00", "50005000000000.00");
    }

    @Test
    void aritmeticaFueraDeRango() throws Exception {
        verificarError(
                "/api/sucesiones/aritmetica",
                "{\"primero\":50,\"diferencia\":10,\"n\":0}",
                "FUERA_DE_RANGO");
    }

    @Test
    void aritmeticaPrimeroFueraDeRango() throws Exception {
        verificarError(
                "/api/sucesiones/aritmetica",
                "{\"primero\":1000001,\"diferencia\":10,\"n\":5}",
                "FUERA_DE_RANGO");
    }

    @Test
    void aritmeticaDiferenciaFueraDeRango() throws Exception {
        verificarError(
                "/api/sucesiones/aritmetica",
                "{\"primero\":50,\"diferencia\":-1000001,\"n\":5}",
                "FUERA_DE_RANGO");
    }

    @Test
    void aritmeticaNMaximoInvalido() throws Exception {
        verificarError(
                "/api/sucesiones/aritmetica",
                "{\"primero\":50,\"diferencia\":10,\"n\":10001}",
                "FUERA_DE_RANGO");
    }

    @Test
    void aritmeticaSolicitudInvalida() throws Exception {
        verificarError(
                "/api/sucesiones/aritmetica",
                "{\"primero\":50,\"n\":5}",
                "SOLICITUD_INVALIDA");
    }

    @Test
    void aritmeticaTipoIncorrecto() throws Exception {
        verificarError(
                "/api/sucesiones/aritmetica",
                "{\"primero\":50,\"diferencia\":10,\"n\":2.5}",
                "SOLICITUD_INVALIDA");
    }

    @Test
    void aritmeticaRedondeo() throws Exception {
        verificarResultado(
                "/api/sucesiones/aritmetica",
                "{\"primero\":1.005,\"diferencia\":0,\"n\":1}",
                "1.01", "1.01");
    }

    @Test
    void aritmeticaDiferenciaNegativa() throws Exception {
        verificarResultado(
                "/api/sucesiones/aritmetica",
                "{\"primero\":10,\"diferencia\":-2,\"n\":5}",
                "2.00", "30.00");
    }

    // Pruebas de sucesiones geometricas

    @Test
    void geometricaCorrecta() throws Exception {
        verificarResultado(
                "/api/sucesiones/geometrica",
                "{\"primero\":100000,\"razon\":1.05,\"n\":12}",
                "171033.94", "1591712.65");
    }

    @Test
    void geometricaRazonUno() throws Exception {
        verificarResultado(
                "/api/sucesiones/geometrica",
                "{\"primero\":100,\"razon\":1,\"n\":5}",
                "100.00", "500.00");
    }

    @Test
    void geometricaLimiteMinimo() throws Exception {
        verificarResultado(
                "/api/sucesiones/geometrica",
                "{\"primero\":50,\"razon\":2,\"n\":1}",
                "50.00", "50.00");
    }

    @Test
    void geometricaLimiteMaximo() throws Exception {
        verificarResultado(
                "/api/sucesiones/geometrica",
                "{\"primero\":1000000,\"razon\":1,\"n\":100}",
                "1000000.00", "100000000.00");
    }

    @Test
    void geometricaFueraDeRango() throws Exception {
        verificarError(
                "/api/sucesiones/geometrica",
                "{\"primero\":50,\"razon\":11,\"n\":5}",
                "FUERA_DE_RANGO");
    }

    @Test
    void geometricaPrimeroFueraDeRango() throws Exception {
        verificarError(
                "/api/sucesiones/geometrica",
                "{\"primero\":-1000001,\"razon\":2,\"n\":5}",
                "FUERA_DE_RANGO");
    }

    @Test
    void geometricaNMaximoInvalido() throws Exception {
        verificarError(
                "/api/sucesiones/geometrica",
                "{\"primero\":50,\"razon\":2,\"n\":101}",
                "FUERA_DE_RANGO");
    }

    @Test
    void geometricaSolicitudInvalida() throws Exception {
        verificarError(
                "/api/sucesiones/geometrica",
                "{\"primero\":50,\"n\":5}",
                "SOLICITUD_INVALIDA");
    }

    @Test
    void geometricaTipoIncorrecto() throws Exception {
        verificarError(
                "/api/sucesiones/geometrica",
                "{\"primero\":50,\"razon\":\"texto\",\"n\":5}",
                "SOLICITUD_INVALIDA");
    }

    @Test
    void geometricaRedondeo() throws Exception {
        verificarResultado(
                "/api/sucesiones/geometrica",
                "{\"primero\":1.005,\"razon\":2,\"n\":1}",
                "1.01", "1.01");
    }

    @Test
    void geometricaRazonNegativa() throws Exception {
        verificarResultado(
                "/api/sucesiones/geometrica",
                "{\"primero\":10,\"razon\":-2,\"n\":4}",
                "-80.00", "-50.00");
    }
}