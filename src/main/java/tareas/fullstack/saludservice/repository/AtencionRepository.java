package tareas.fullstack.saludservice.repository;

import tareas.fullstack.saludservice.model.Atencion;
import tareas.fullstack.saludservice.model.Medico;
import tareas.fullstack.saludservice.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface AtencionRepository extends JpaRepository<Atencion, Long> {
  List<Atencion> findByPaciente(Paciente paciente);

  List<Atencion> findByMedico(Medico medico);

  List<Atencion> findByFechaHoraBetween(LocalDateTime from, LocalDateTime to);
}
