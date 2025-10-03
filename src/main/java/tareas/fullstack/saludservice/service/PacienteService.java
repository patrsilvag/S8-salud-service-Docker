package tareas.fullstack.saludservice.service;

import tareas.fullstack.saludservice.model.Paciente;
import tareas.fullstack.saludservice.repository.PacienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class PacienteService {
  private final PacienteRepository repo;

  public PacienteService(PacienteRepository repo) {
    this.repo = repo;
  }

  @Transactional(readOnly = true)
  public List<Paciente> listar() {
    return repo.findAll();
  }

  @Transactional(readOnly = true)
  public Optional<Paciente> buscar(Long id) {
    return repo.findById(id);
  }

  @Transactional(readOnly = true)
  public List<Paciente> buscarPorNombreOEmail(String q) {
    if (q == null || q.isBlank())
      return List.of();
    return repo.findByNombreContainingIgnoreCaseOrEmailContainingIgnoreCase(q, q);
  }

  @Transactional
  public Paciente crear(Paciente p) {
    return repo.save(p);
  }

  @Transactional
  public Optional<Paciente> actualizar(Long id, Paciente datos) {
    return repo.findById(id).map(p -> {
      p.setNombre(datos.getNombre());
      p.setEmail(datos.getEmail());
      p.setEdad(datos.getEdad());
      return repo.save(p);
    });
  }

  @Transactional
  public Optional<Paciente> eliminar(Long id) {
    return repo.findById(id).map(ent -> {
      repo.delete(ent);
      return ent; // lo devolvemos para serializarlo en el controller
    });
  }
}
