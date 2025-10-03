package tareas.fullstack.saludservice.hateoas;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.Link;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

import tareas.fullstack.saludservice.controller.PacienteController;
import tareas.fullstack.saludservice.controller.MedicoController;
import tareas.fullstack.saludservice.controller.AtencionController;

import tareas.fullstack.saludservice.dto.PacienteDTO;
import tareas.fullstack.saludservice.dto.MedicoDTO;
import tareas.fullstack.saludservice.dto.AtencionDTO;

import java.util.List;
import java.util.stream.Collectors;

public class HateoasLinks {

  // ---------- Paciente ----------
  public static EntityModel<PacienteDTO> pacienteModel(PacienteDTO dto) {
    String base = linkTo(PacienteController.class).toUri().toString(); // /api/pacientes
    return EntityModel.of(dto, Link.of(base + "/byId?id=" + dto.getId()).withSelfRel(),
        Link.of(base + "/list").withRel("collection"),
        Link.of(base + "/historial?id=" + dto.getId()).withRel("historial"));
  }

  public static CollectionModel<EntityModel<PacienteDTO>> pacienteCollection(
      List<PacienteDTO> dtos) {
    String base = linkTo(PacienteController.class).toUri().toString();
    List<EntityModel<PacienteDTO>> items =
        dtos.stream().map(HateoasLinks::pacienteModel).collect(Collectors.toList());
    return CollectionModel.of(items, Link.of(base + "/list").withSelfRel());
  }

  // ---------- Medico ----------
  public static EntityModel<MedicoDTO> medicoModel(MedicoDTO dto) {
    String base = linkTo(MedicoController.class).toUri().toString(); // /api/medicos
    return EntityModel.of(dto, Link.of(base + "/byId?id=" + dto.getId()).withSelfRel(),
        Link.of(base + "/list").withRel("collection"));
  }

  public static CollectionModel<EntityModel<MedicoDTO>> medicoCollection(List<MedicoDTO> dtos) {
    String base = linkTo(MedicoController.class).toUri().toString();
    List<EntityModel<MedicoDTO>> items =
        dtos.stream().map(HateoasLinks::medicoModel).collect(Collectors.toList());
    return CollectionModel.of(items, Link.of(base + "/list").withSelfRel());
  }

  // ---------- Atencion ----------
  public static EntityModel<AtencionDTO> atencionModel(AtencionDTO dto) {
    String base = linkTo(AtencionController.class).toUri().toString(); // /api/atenciones
    String basePac = linkTo(PacienteController.class).toUri().toString();
    String baseMed = linkTo(MedicoController.class).toUri().toString();

    return EntityModel.of(dto, Link.of(base + "/byId?id=" + dto.getId()).withSelfRel(),
        Link.of(base + "/list").withRel("collection"),
        Link.of(base + "/byPaciente?pacienteId=" + dto.getPacienteId()).withRel("delPaciente"),
        Link.of(base + "/byMedico?medicoId=" + dto.getMedicoId()).withRel("delMedico"),
        Link.of(basePac + "/byId?id=" + dto.getPacienteId()).withRel("paciente"),
        Link.of(baseMed + "/byId?id=" + dto.getMedicoId()).withRel("medico"));
  }

  public static CollectionModel<EntityModel<AtencionDTO>> atencionCollection(
      List<AtencionDTO> dtos) {
    String base = linkTo(AtencionController.class).toUri().toString();
    List<EntityModel<AtencionDTO>> items =
        dtos.stream().map(HateoasLinks::atencionModel).collect(Collectors.toList());
    return CollectionModel.of(items, Link.of(base + "/list").withSelfRel());
  }
}
