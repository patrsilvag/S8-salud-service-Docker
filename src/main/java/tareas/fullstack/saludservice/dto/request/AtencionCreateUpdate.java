package tareas.fullstack.saludservice.dto.request;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public class AtencionCreateUpdate {
  @NotNull
  private Long pacienteId;
  @NotNull
  private Long medicoId;
  @NotNull
  private LocalDateTime fechaHora;
  @NotBlank
  private String motivo;
  private String indicaciones;

  public Long getPacienteId() {
    return pacienteId;
  }

  public void setPacienteId(Long pacienteId) {
    this.pacienteId = pacienteId;
  }

  public Long getMedicoId() {
    return medicoId;
  }

  public void setMedicoId(Long medicoId) {
    this.medicoId = medicoId;
  }

  public LocalDateTime getFechaHora() {
    return fechaHora;
  }

  public void setFechaHora(LocalDateTime fechaHora) {
    this.fechaHora = fechaHora;
  }

  public String getMotivo() {
    return motivo;
  }

  public void setMotivo(String motivo) {
    this.motivo = motivo;
  }

  public String getIndicaciones() {
    return indicaciones;
  }

  public void setIndicaciones(String indicaciones) {
    this.indicaciones = indicaciones;
  }
}
