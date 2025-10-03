package tareas.fullstack.saludservice.controller;

import tareas.fullstack.saludservice.model.Atencion;
import tareas.fullstack.saludservice.service.AtencionService;
import tareas.fullstack.saludservice.dto.AtencionDTO;
import tareas.fullstack.saludservice.dto.request.AtencionCreateUpdate;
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
@RequestMapping("/api/atenciones")
public class AtencionController {
  private final AtencionService service;

  public AtencionController(AtencionService service) {
    this.service = service;
  }

  private AtencionDTO toDTO(Atencion a) {
    var p = a.getPaciente();
    var m = a.getMedico();
    return new AtencionDTO(a.getId(), p != null ? p.getId() : null,
        p != null ? p.getNombre() : null, m != null ? m.getId() : null,
        m != null ? m.getNombre() : null, a.getFechaHora(), a.getMotivo(), a.getIndicaciones());
  }

  @GetMapping
  public ResponseEntity<CollectionModel<EntityModel<AtencionDTO>>> listar() {
    List<EntityModel<AtencionDTO>> items = service.listar().stream().map(this::toDTO)
        .map(dto -> EntityModel.of(dto, linkTo(AtencionController.class).withRel("collection"),
            linkTo(AtencionController.class).slash(dto.getId()).withRel("update"),
            linkTo(AtencionController.class).slash(dto.getId()).withRel("delete")))
        .collect(Collectors.toList());

    CollectionModel<EntityModel<AtencionDTO>> model =
        CollectionModel.of(items, linkTo(AtencionController.class).withSelfRel(),
            linkTo(AtencionController.class).withRel("create"));

    return ResponseEntity.ok(model);
  }

  @PostMapping
  public ResponseEntity<EntityModel<AtencionDTO>> crear(
      @Valid @RequestBody AtencionCreateUpdate req) {
    Atencion a = new Atencion();
    a.setFechaHora(req.getFechaHora());
    a.setMotivo(req.getMotivo());
    a.setIndicaciones(req.getIndicaciones());

    return service.crear(req.getPacienteId(), req.getMedicoId(), a)
        .<ResponseEntity<EntityModel<AtencionDTO>>>map(creado -> {
          EntityModel<AtencionDTO> body =
              EntityModel.of(toDTO(creado), linkTo(AtencionController.class).withRel("collection"),
                  linkTo(AtencionController.class).slash(creado.getId()).withRel("update"),
                  linkTo(AtencionController.class).slash(creado.getId()).withRel("delete"));
          return ResponseEntity.created(URI.create("/api/atenciones/" + creado.getId())).body(body);
        }).orElseGet(() -> ResponseEntity.badRequest().body(EntityModel.of(new AtencionDTO(),
            linkTo(AtencionController.class).withRel("collection"))));
  }

  @PutMapping("/{id}")
  public ResponseEntity<?> actualizar(@PathVariable Long id,
      @Valid @RequestBody AtencionCreateUpdate req) {
    Atencion datos = new Atencion();
    datos.setFechaHora(req.getFechaHora());
    datos.setMotivo(req.getMotivo());
    datos.setIndicaciones(req.getIndicaciones());
    return service.actualizar(id, datos)
        .<ResponseEntity<?>>map(a -> ResponseEntity
            .ok(EntityModel.of(toDTO(a), linkTo(AtencionController.class).withRel("collection"),
                linkTo(AtencionController.class).slash(a.getId()).withSelfRel(),
                linkTo(AtencionController.class).slash(a.getId()).withRel("update"),
                linkTo(AtencionController.class).slash(a.getId()).withRel("delete"))))
        .orElseGet(
            () -> ResponseEntity.status(404).body(Map.of("error", "Atención no encontrada")));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<?> eliminar(@PathVariable Long id) {
    return service.eliminar(id)
        .<ResponseEntity<?>>map(a -> ResponseEntity
            .ok(EntityModel.of(toDTO(a), linkTo(AtencionController.class).withRel("collection"),
                linkTo(AtencionController.class).slash(a.getId()).withRel("update"),
                linkTo(AtencionController.class).slash(a.getId()).withRel("delete"))))
        .orElseGet(
            () -> ResponseEntity.status(404).body(Map.of("error", "Atención no encontrada")));
  }
}
