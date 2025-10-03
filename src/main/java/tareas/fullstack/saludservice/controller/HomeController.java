package tareas.fullstack.saludservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

// Controlador simple que muestra un mensaje de bienvenida y lista de endpoints
@RestController
public class HomeController {
  // Cuando abres http://localhost:8081/, devuelve un JSON con info del servicio
  @GetMapping("/")
  public Map<String, Object> index() {
    return Map.of("name", "salud-service ", "description",
        "Micorservicio Crud, Base de dato, Docker, test", "endpoints",
        List.of("/api/pacientes/", "/api/medicos/", "/api/atenciones/"));
  }
}
