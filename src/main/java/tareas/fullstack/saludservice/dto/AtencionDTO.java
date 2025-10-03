package tareas.fullstack.saludservice.dto;

import java.time.LocalDateTime;

public class AtencionDTO {
  private Long id;
  private Long pacienteId;
  private String pacienteNombre;
  private Long medicoId;
  private String medicoNombre;
  private LocalDateTime fechaHora;
  private String motivo;
  private String indicaciones;

  public AtencionDTO() {}

  public AtencionDTO(Long id, Long pacienteId, String pacienteNombre, Long medicoId,
      String medicoNombre, LocalDateTime fechaHora, String motivo, String indicaciones) {
    this.id = id;
    this.pacienteId = pacienteId;
    this.pacienteNombre = pacienteNombre;
    this.medicoId = medicoId;
    this.medicoNombre = medicoNombre;
    this.fechaHora = fechaHora;
    this.motivo = motivo;
    this.indicaciones = indicaciones;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Long getPacienteId() {
    return pacienteId;
  }

  public void setPacienteId(Long pacienteId) {
    this.pacienteId = pacienteId;
  }

  public String getPacienteNombre() {
    return pacienteNombre;
  }

  public void setPacienteNombre(String pacienteNombre) {
    this.pacienteNombre = pacienteNombre;
  }

  public Long getMedicoId() {
    return medicoId;
  }

  public void setMedicoId(Long medicoId) {
    this.medicoId = medicoId;
  }

  public String getMedicoNombre() {
    return medicoNombre;
  }

  public void setMedicoNombre(String medicoNombre) {
    this.medicoNombre = medicoNombre;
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
