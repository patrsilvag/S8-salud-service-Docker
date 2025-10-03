package tareas.fullstack.saludservice.service;

import tareas.fullstack.saludservice.model.Atencion;
import tareas.fullstack.saludservice.model.Medico;
import tareas.fullstack.saludservice.model.Paciente;
import tareas.fullstack.saludservice.repository.AtencionRepository;
import tareas.fullstack.saludservice.repository.MedicoRepository;
import tareas.fullstack.saludservice.repository.PacienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AtencionService {
  private final AtencionRepository repo;
  private final PacienteRepository pacienteRepo;
  private final MedicoRepository medicoRepo;

  public AtencionService(AtencionRepository repo, PacienteRepository pRepo,
      MedicoRepository mRepo) {
    this.repo = repo;
    this.pacienteRepo = pRepo;
    this.medicoRepo = mRepo;
  }

  @Transactional(readOnly = true)
  public List<Atencion> listar() {
    return repo.findAll();
  }

  @Transactional(readOnly = true)
  public Optional<Atencion> buscar(Long id) {
    return repo.findById(id);
  }

  @Transactional(readOnly = true)
  public List<Atencion> porPaciente(Long pacienteId) {
    return pacienteRepo.findById(pacienteId).map(repo::findByPaciente).orElse(List.of());
  }

  @Transactional(readOnly = true)
  public List<Atencion> porMedico(Long medicoId) {
    return medicoRepo.findById(medicoId).map(repo::findByMedico).orElse(List.of());
  }

  @Transactional(readOnly = true)
  public List<Atencion> porRango(LocalDateTime from, LocalDateTime to) {
    return repo.findByFechaHoraBetween(from, to);
  }

  @Transactional
  public Optional<Atencion> crear(Long pacienteId, Long medicoId, Atencion a) {
    Optional<Paciente> p = pacienteRepo.findById(pacienteId);
    Optional<Medico> m = medicoRepo.findById(medicoId);
    if (p.isEmpty() || m.isEmpty())
      return Optional.empty();
    a.setPaciente(p.get());
    a.setMedico(m.get());
    return Optional.of(repo.save(a));
  }

  @Transactional
  public Optional<Atencion> actualizar(Long id, Atencion datos) {
    return repo.findById(id).map(a -> {
      if (datos.getPaciente() != null)
        a.setPaciente(datos.getPaciente());
      if (datos.getMedico() != null)
        a.setMedico(datos.getMedico());
      if (datos.getFechaHora() != null)
        a.setFechaHora(datos.getFechaHora());
      if (datos.getMotivo() != null)
        a.setMotivo(datos.getMotivo());
      a.setIndicaciones(datos.getIndicaciones());
      return repo.save(a);
    });
  }

  @Transactional
  public Optional<Atencion> eliminar(Long id) {
    return repo.findById(id).map(ent -> {
      repo.delete(ent);
      return ent;
    });
  }
}
