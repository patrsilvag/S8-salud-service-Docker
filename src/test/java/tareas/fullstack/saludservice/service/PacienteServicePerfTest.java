package tareas.fullstack.saludservice.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
// import tareas.fullstack.saludservice.dto.PacienteDTO;
import tareas.fullstack.saludservice.model.Paciente;
import tareas.fullstack.saludservice.repository.PacienteRepository;

import java.util.List;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PacienteServicePerfTest {

  @Mock
  PacienteRepository repository;
  @InjectMocks
  PacienteService service;

  @Test
    @Timeout(value = 300, unit = TimeUnit.MILLISECONDS)
    void listar_debeResponderRapido() {
        when(repository.findAll()).thenReturn(List.of(new Paciente(), new Paciente()));
        var out = service.listar(); // asume que mapea a DTO o devuelve entidades
        assertThat(out).hasSize(2);
    }
}
