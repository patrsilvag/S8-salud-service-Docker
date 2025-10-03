package tareas.fullstack.saludservice.controller;

import tareas.fullstack.saludservice.model.Paciente;
import tareas.fullstack.saludservice.service.PacienteService;
import tareas.fullstack.saludservice.dto.PacienteDTO;
import tareas.fullstack.saludservice.dto.request.PacienteCreateUpdate;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {
  private final PacienteService service;

  public PacienteController(PacienteService service) {
    this.service = service;
  }

  private PacienteDTO toDTO(Paciente p) {
    return new PacienteDTO(p.getId(), p.getNombre(), p.getEmail(), p.getEdad());
  }

  // LIST (antes: List<PacienteDTO>)
  @GetMapping
  public ResponseEntity<CollectionModel<EntityModel<PacienteDTO>>> listar() {
    List<EntityModel<PacienteDTO>> items = service.listar().stream().map(this::toDTO)
        .map(dto -> EntityModel.of(dto,
            // enlace a la colección (self del recurso lista)
            linkTo(methodOn(PacienteController.class).listar()).withRel("collection"),
            // enlaces a operaciones existentes sobre el recurso individual (mismo endpoint
            // PUT/DELETE)
            linkTo(PacienteController.class).slash(dto.getId()).withRel("update"),
            linkTo(PacienteController.class).slash(dto.getId()).withRel("delete")))
        .collect(Collectors.toList());

    CollectionModel<EntityModel<PacienteDTO>> model = CollectionModel.of(items,
        // self del listado
        linkTo(methodOn(PacienteController.class).listar()).withSelfRel(),
        // hint de creación (POST en /api/pacientes)
        linkTo(PacienteController.class).withRel("create"));

    return ResponseEntity.ok(model);
  }

  @PostMapping
  public ResponseEntity<EntityModel<PacienteDTO>> crear(
      @Valid @RequestBody PacienteCreateUpdate req) {
    Paciente p = new Paciente(null, req.getNombre(), req.getEmail(), req.getEdad());
    Paciente creado = service.crear(p);

    EntityModel<PacienteDTO> body = EntityModel.of(toDTO(creado),
        linkTo(methodOn(PacienteController.class).listar()).withRel("collection"),
        linkTo(PacienteController.class).slash(creado.getId()).withRel("update"),
        linkTo(PacienteController.class).slash(creado.getId()).withRel("delete"));

    return ResponseEntity.created(URI.create("/api/pacientes/" + creado.getId())).body(body);
  }

  @PutMapping("/{id}")
  public ResponseEntity<?> actualizar(@PathVariable Long id,
      @Valid @RequestBody PacienteCreateUpdate req) {
    Paciente datos = new Paciente(null, req.getNombre(), req.getEmail(), req.getEdad());
    return service.actualizar(id, datos)
        .<ResponseEntity<?>>map(p -> ResponseEntity.ok(EntityModel.of(toDTO(p),
            linkTo(methodOn(PacienteController.class).listar()).withRel("collection"),
            linkTo(PacienteController.class).slash(p.getId()).withSelfRel(), // mismo recurso por su
                                                                             // id
            linkTo(PacienteController.class).slash(p.getId()).withRel("update"),
            linkTo(PacienteController.class).slash(p.getId()).withRel("delete"))))
        .orElseGet(
            () -> ResponseEntity.status(404).body(Map.of("error", "Paciente no encontrado")));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<?> eliminar(@PathVariable Long id) {
    return service.eliminar(id)
        .<ResponseEntity<?>>map(p -> ResponseEntity.ok(EntityModel.of(toDTO(p),
            linkTo(methodOn(PacienteController.class).listar()).withRel("collection"),
            linkTo(PacienteController.class).slash(p.getId()).withRel("update"),
            linkTo(PacienteController.class).slash(p.getId()).withRel("delete")))) // 200 + JSON del
                                                                                   // eliminado con
                                                                                   // links
        .orElseGet(
            () -> ResponseEntity.status(404).body(Map.of("error", "Paciente no encontrado")));
  }
}
