package tareas.fullstack.saludservice.service;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * IT que levanta el contexto real y verifica HATEOAS en la colección de pacientes.
 */
@SpringBootTest
@AutoConfigureMockMvc
class SaludServiceITDisabled {

  @Autowired
  private MockMvc mockMvc;

  @Test
  void pacientes_listado_incluyeLinkSelf_enCollectionRoot() throws Exception {
    // Si tu listado está en otra ruta (p.ej. "/api/pacientes/list"),
    // cambia la URL de abajo a la que devuelve CollectionModel:
    mockMvc.perform(get("/api/pacientes")).andExpect(status().isOk())
        // Verifica enlace HATEOAS self en la raíz del CollectionModel
        .andExpect(jsonPath("$._links.self.href").exists());
  }
}
