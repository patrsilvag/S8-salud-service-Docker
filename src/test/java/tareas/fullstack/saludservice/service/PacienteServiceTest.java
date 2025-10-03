package tareas.fullstack.saludservice.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import tareas.fullstack.saludservice.model.Paciente;
import tareas.fullstack.saludservice.repository.PacienteRepository;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PacienteServiceTest {

  @Mock
  PacienteRepository repository;
  @InjectMocks
  PacienteService service;

  private Paciente nuevo(String n, String e, Integer edad) {
    var p = new Paciente();
    p.setNombre(n);
    p.setEmail(e);
    p.setEdad(edad);
    return p;
  }

  @Test
  @DisplayName("crear: persiste paciente y retorna entidad con ID")
  void crear_persisteYRetornaConId() {
    var entrada = nuevo("Ana", "ana@mail.com", 28);
    var persistido = nuevo("Ana", "ana@mail.com", 28);
    persistido.setId(101L);
    when(repository.save(any(Paciente.class))).thenReturn(persistido);

    var out = service.crear(entrada);

    var cap = ArgumentCaptor.forClass(Paciente.class);
    verify(repository).save(cap.capture());
    assertThat(cap.getValue().getId()).isNull(); // antes de persistir
    assertThat(out.getId()).isEqualTo(101L); // repo asigna id
    verifyNoMoreInteractions(repository);
  }

  @Test
  @DisplayName("actualizar: retorna Optional.of(actualizado) cuando existe")
  void actualizar_actualizaSiExiste() {
    Long id = 7L;
    var existente = nuevo("Juan", "j@x.cl", 30);
    existente.setId(id);
    var cambios = nuevo("Juan P.", "jp@x.cl", 31);
    var actualizado = nuevo("Juan P.", "jp@x.cl", 31);
    actualizado.setId(id);

    when(repository.findById(id)).thenReturn(Optional.of(existente));
    when(repository.save(any(Paciente.class))).thenReturn(actualizado);

    var out = service.actualizar(id, cambios);

    assertThat(out).isPresent();
    assertThat(out.get().getNombre()).isEqualTo("Juan P.");
    verify(repository).findById(id);
    verify(repository).save(any(Paciente.class));
    verifyNoMoreInteractions(repository);
  }
}
