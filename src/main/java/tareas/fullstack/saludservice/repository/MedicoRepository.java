package tareas.fullstack.saludservice.repository;

import tareas.fullstack.saludservice.model.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MedicoRepository extends JpaRepository<Medico, Long> {
  List<Medico> findByNombreContainingIgnoreCaseOrEspecialidadContainingIgnoreCaseOrEmailContainingIgnoreCase(
      String nombre, String especialidad, String email);
}
