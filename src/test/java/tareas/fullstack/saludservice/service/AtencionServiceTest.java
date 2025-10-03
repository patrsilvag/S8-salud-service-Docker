package tareas.fullstack.saludservice.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import tareas.fullstack.saludservice.model.Atencion;
import tareas.fullstack.saludservice.repository.AtencionRepository;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AtencionServiceTest {

  @Mock
  AtencionRepository repository;
  @InjectMocks
  AtencionService service;

  @Test
  @DisplayName("actualizar: retorna Optional.of(actualizada) cuando existe la atención")
  void actualizar_actualizaSiExiste() {
    Long id = 5L;
    var existente = new Atencion();
    existente.setId(id);
    existente.setMotivo("Dolor");
    existente.setIndicaciones("Reposo");
    existente.setFechaHora(LocalDateTime.of(2025, 10, 1, 10, 0));

    var cambios = new Atencion();
    cambios.setMotivo("Dolor lumbar");
    cambios.setIndicaciones("Kinesiología");
    cambios.setFechaHora(LocalDateTime.of(2025, 10, 2, 9, 30));

    var actualizado = new Atencion();
    actualizado.setId(id);
    actualizado.setMotivo("Dolor lumbar");
    actualizado.setIndicaciones("Kinesiología");
    actualizado.setFechaHora(LocalDateTime.of(2025, 10, 2, 9, 30));

    when(repository.findById(id)).thenReturn(Optional.of(existente));
    when(repository.save(any(Atencion.class))).thenReturn(actualizado);

    var out = service.actualizar(id, cambios);

    assertThat(out).isPresent();
    assertThat(out.get().getMotivo()).isEqualTo("Dolor lumbar");
    verify(repository).findById(id);
    verify(repository).save(any(Atencion.class));
    verifyNoMoreInteractions(repository);
  }

  @Test
  @DisplayName("actualizar: retorna Optional.empty() cuando NO existe la atención")
  void actualizar_retornaEmptySiNoExiste() {
    Long id = 999L;
    when(repository.findById(id)).thenReturn(Optional.empty());

    var out = service.actualizar(id, new Atencion());

    assertThat(out).isEmpty();
    verify(repository).findById(id);
    verifyNoMoreInteractions(repository);
  }
}
