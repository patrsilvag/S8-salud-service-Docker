package tareas.fullstack.saludservice.service;

import tareas.fullstack.saludservice.model.Medico;
import tareas.fullstack.saludservice.repository.MedicoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class MedicoService {
  private final MedicoRepository repo;

  public MedicoService(MedicoRepository repo) {
    this.repo = repo;
  }

  @Transactional(readOnly = true)
  public List<Medico> listar() {
    return repo.findAll();
  }

  @Transactional(readOnly = true)
  public Optional<Medico> buscar(Long id) {
    return repo.findById(id);
  }

  @Transactional(readOnly = true)
  public List<Medico> buscarPor(String q) {
    if (q == null || q.isBlank())
      return List.of();
    return repo
        .findByNombreContainingIgnoreCaseOrEspecialidadContainingIgnoreCaseOrEmailContainingIgnoreCase(
            q, q, q);
  }

  @Transactional
  public Medico crear(Medico m) {
    return repo.save(m);
  }

  @Transactional
  public Optional<Medico> actualizar(Long id, Medico datos) {
    return repo.findById(id).map(m -> {
      m.setNombre(datos.getNombre());
      m.setEspecialidad(datos.getEspecialidad());
      m.setEmail(datos.getEmail());
      return repo.save(m);
    });
  }

  @Transactional
  public Optional<Medico> eliminar(Long id) {
    return repo.findById(id).map(ent -> {
      repo.delete(ent);
      return ent;
    });
  }
}
