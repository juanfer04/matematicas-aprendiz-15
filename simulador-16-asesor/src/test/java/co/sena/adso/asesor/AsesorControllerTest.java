package co.sena.adso.asesor;

import co.sena.adso.asesor.controller.AsesorController;
import co.sena.adso.asesor.service.AsesorService;
import co.sena.adso.asesor.exception.GlobalExceptionHandler;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.client.RestClient;

import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withBadRequest;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withServerError;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

class AsesorControllerTest {

    private MockMvc mockMvc;
    private MockRestServiceServer servidor;

    private final String url = "http://localhost:8090";
    private final String ruta = "/api/simulador/asesor";

    @BeforeEach
    void configurar() {

        RestClient.Builder builder = RestClient.builder()
                .baseUrl(url);

        servidor = MockRestServiceServer.bindTo(builder).build();

        AsesorService service = new AsesorService(builder.build());

        mockMvc = MockMvcBuilders
                .standaloneSetup(new AsesorController(service))
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void casoExitosoEnCurso() throws Exception {

        servidor.expect(requestTo(url + "/api/ponderado/nota-necesaria"))
                .andRespond(withSuccess(
                        "{\"notaNecesaria\":3.23,\"posible\":true}",
                        MediaType.APPLICATION_JSON));

        mockMvc.perform(post(ruta)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"notas\":[{\"valor\":3.2,\"peso\":30},{\"valor\":2.5,\"peso\":30}]}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado").value("EN_CURSO"))
                .andExpect(jsonPath("$.notaNecesaria").value(3.23))
                .andExpect(jsonPath("$.posible").value(true))
                .andExpect(jsonPath("$.promedio").doesNotExist());

        servidor.verify();
    }

    @Test
    void casoAprobado() throws Exception {

        servidor.expect(requestTo(url + "/api/ponderado/promedio"))
                .andRespond(withSuccess(
                        "{\"promedio\":3.47}",
                        MediaType.APPLICATION_JSON));

        mockMvc.perform(post(ruta)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"notas\":[{\"valor\":3.5,\"peso\":50},{\"valor\":3.4,\"peso\":50}]}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado").value("APROBADO"))
                .andExpect(jsonPath("$.promedio").value(3.47))
                .andExpect(jsonPath("$.notaNecesaria").doesNotExist())
                .andExpect(jsonPath("$.posible").doesNotExist());

        servidor.verify();
    }

    @Test
    void casoReprobado() throws Exception {

        servidor.expect(requestTo(url + "/api/ponderado/promedio"))
                .andRespond(withSuccess(
                        "{\"promedio\":3.47}",
                        MediaType.APPLICATION_JSON));

        mockMvc.perform(post(ruta)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"notas\":[{\"valor\":3.5,\"peso\":50},{\"valor\":3.4,\"peso\":50}],\"meta\":4.0}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado").value("REPROBADO"))
                .andExpect(jsonPath("$.promedio").value(3.47));

        servidor.verify();
    }

    @Test
    void solicitudInvalidaSinLlamarProveedor() throws Exception {

        mockMvc.perform(post(ruta)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.codigo").value("SOLICITUD_INVALIDA"));

        servidor.verify();
    }

    @Test
    void proveedorRechazaDatos() throws Exception {

        servidor.expect(requestTo(url + "/api/ponderado/nota-necesaria"))
                .andRespond(withBadRequest()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body("{\"codigo\":\"FUERA_DE_RANGO\",\"mensaje\":\"Nota fuera de rango\"}"));

        mockMvc.perform(post(ruta)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"notas\":[{\"valor\":8,\"peso\":30}]}"))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.codigo").value("DATOS_RECHAZADOS"))
                .andExpect(jsonPath("$.mensaje").value("Nota fuera de rango"));

        servidor.verify();
    }

    @Test
    void proveedorNoDisponible() throws Exception {

        servidor.expect(requestTo(url + "/api/ponderado/nota-necesaria"))
                .andRespond(withServerError());

        mockMvc.perform(post(ruta)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"notas\":[{\"valor\":3.2,\"peso\":30}]}"))
                .andExpect(status().isServiceUnavailable())
                .andExpect(jsonPath("$.codigo").value("PROVEEDOR_NO_DISPONIBLE"));

        servidor.verify();
    }
}