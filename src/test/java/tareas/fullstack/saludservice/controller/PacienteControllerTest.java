package tareas.fullstack.saludservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tareas.fullstack.saludservice.dto.request.PacienteCreateUpdate;
import tareas.fullstack.saludservice.model.Paciente;
import tareas.fullstack.saludservice.service.PacienteService;

import java.util.Optional;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Tests del PacienteController usando el contexto real web de Spring (SpringBootTest +
 * AutoConfigureMockMvc). Se mockea PacienteService para aislar el controlador.
 */
@SpringBootTest
@AutoConfigureMockMvc
class PacienteControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @MockBean
  private PacienteService pacienteService;

  private PacienteCreateUpdate req(String nombre, String email, Integer edad) {
    PacienteCreateUpdate r = new PacienteCreateUpdate();
    r.setNombre(nombre);
    r.setEmail(email);
    r.setEdad(edad);
    return r;
  }

  @Test
  @DisplayName("POST /api/pacientes → 201 Created con Location y body (HAL)")
  void crear_devuelve201YLocation() throws Exception {
    // Arrange: lo que devolverá el service al crear
    Paciente creado = new Paciente();
    creado.setId(10L);
    creado.setNombre("Ana");
    creado.setEmail("ana@mail.com");
    creado.setEdad(28);

    when(pacienteService.crear(any(Paciente.class))).thenReturn(creado);

    // Body de entrada
    var body = objectMapper.writeValueAsString(req("Ana", "ana@mail.com", 28));

    // Act + Assert
    mockMvc.perform(post("/api/pacientes").contentType(MediaType.APPLICATION_JSON).content(body))
        .andExpect(status().isCreated())
        // Location: /api/pacientes/10
        .andExpect(header().string("Location", containsString("/api/pacientes/10")))
        // Respuesta en HAL
        .andExpect(content().contentTypeCompatibleWith(MediaTypes.HAL_JSON))
        .andExpect(jsonPath("$.id").value(10)).andExpect(jsonPath("$.nombre").value("Ana"))
        .andExpect(jsonPath("$.email").value("ana@mail.com"))
        .andExpect(jsonPath("$.edad").value(28));
  }

  @Test
  @DisplayName("PUT /api/pacientes/{id} → 404 cuando no existe")
  void actualizar_retorna404SiNoExiste() throws Exception {
    Long idInexistente = 999L;

    // Arrange: service.actualizar devuelve Optional.empty()
    when(pacienteService.actualizar(eq(idInexistente), any(Paciente.class)))
        .thenReturn(Optional.empty());

    var body = objectMapper.writeValueAsString(req("Juan", "j@x.cl", 31));

    // Act + Assert
    mockMvc
        .perform(put("/api/pacientes/{id}", idInexistente).contentType(MediaType.APPLICATION_JSON)
            .content(body))
        .andExpect(status().isNotFound())
        .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
        // El controlador arma: {"error":"Paciente no encontrado"}
        .andExpect(jsonPath("$.error").value("Paciente no encontrado"));
  }
}
