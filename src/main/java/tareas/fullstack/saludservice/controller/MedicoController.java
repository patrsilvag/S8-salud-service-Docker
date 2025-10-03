package tareas.fullstack.saludservice.controller;

import tareas.fullstack.saludservice.model.Medico;
import tareas.fullstack.saludservice.service.MedicoService;
import tareas.fullstack.saludservice.dto.MedicoDTO;
import tareas.fullstack.saludservice.dto.request.MedicoCreateUpdate;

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
@RequestMapping("/api/medicos")
public class MedicoController {

  private final MedicoService service;

  public MedicoController(MedicoService service) {
    this.service = service;
  }

  private MedicoDTO toDTO(Medico m) {
    return new MedicoDTO(m.getId(), m.getNombre(), m.getEspecialidad(), m.getEmail());
  }

  // LIST (antes: List<MedicoDTO>)
  @GetMapping
  public ResponseEntity<CollectionModel<EntityModel<MedicoDTO>>> listar() {
    List<EntityModel<MedicoDTO>> items = service.listar().stream().map(this::toDTO)
        .map(dto -> EntityModel.of(dto,
            // self del listado
            linkTo(MedicoController.class).withRel("collection"),
            // operaciones sobre el recurso individual
            linkTo(MedicoController.class).slash(dto.getId()).withRel("update"),
            linkTo(MedicoController.class).slash(dto.getId()).withRel("delete")))
        .collect(Collectors.toList());

    CollectionModel<EntityModel<MedicoDTO>> model =
        CollectionModel.of(items, linkTo(MedicoController.class).withSelfRel(),
            linkTo(MedicoController.class).withRel("create"));

    return ResponseEntity.ok(model);
  }

  @PostMapping
  public ResponseEntity<EntityModel<MedicoDTO>> crear(@Valid @RequestBody MedicoCreateUpdate req) {
    Medico creado =
        service.crear(new Medico(null, req.getNombre(), req.getEspecialidad(), req.getEmail()));

    EntityModel<MedicoDTO> body =
        EntityModel.of(toDTO(creado), linkTo(MedicoController.class).withRel("collection"),
            linkTo(MedicoController.class).slash(creado.getId()).withRel("update"),
            linkTo(MedicoController.class).slash(creado.getId()).withRel("delete"));

    return ResponseEntity.created(URI.create("/api/medicos/" + creado.getId())).body(body);
  }

  @PutMapping("/{id}")
  public ResponseEntity<?> actualizar(@PathVariable Long id,
      @Valid @RequestBody MedicoCreateUpdate req) {
    Medico datos = new Medico(null, req.getNombre(), req.getEspecialidad(), req.getEmail());

    return service.actualizar(id, datos)
        .<ResponseEntity<?>>map(m -> ResponseEntity
            .ok(EntityModel.of(toDTO(m), linkTo(MedicoController.class).withRel("collection"),
                linkTo(MedicoController.class).slash(m.getId()).withSelfRel(),
                linkTo(MedicoController.class).slash(m.getId()).withRel("update"),
                linkTo(MedicoController.class).slash(m.getId()).withRel("delete"))))
        .orElseGet(() -> ResponseEntity.status(404).body(Map.of("error", "Médico no encontrado")));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<?> eliminar(@PathVariable Long id) {
    return service.eliminar(id)
        .<ResponseEntity<?>>map(m -> ResponseEntity
            .ok(EntityModel.of(toDTO(m), linkTo(MedicoController.class).withRel("collection"),
                linkTo(MedicoController.class).slash(m.getId()).withRel("update"),
                linkTo(MedicoController.class).slash(m.getId()).withRel("delete"))))
        .orElseGet(() -> ResponseEntity.status(404).body(Map.of("error", "Médico no encontrado")));
  }
}
