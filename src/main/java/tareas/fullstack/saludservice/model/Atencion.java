package tareas.fullstack.saludservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ATENCION",
    uniqueConstraints = {@UniqueConstraint(name = "UK_ATENCION_PACIENTE_FECHA",
        columnNames = {"PACIENTE_ID", "FECHA_HORA"})})
public class Atencion {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "ID")
  private Long id;

  @NotNull
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "PACIENTE_ID", nullable = false,
      foreignKey = @ForeignKey(name = "FK_ATENCION_PACIENTE"))
  private Paciente paciente;

  @NotNull
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "MEDICO_ID", nullable = false,
      foreignKey = @ForeignKey(name = "FK_ATENCION_MEDICO"))
  private Medico medico;

  @NotNull
  @Column(name = "FECHA_HORA", nullable = false)
  private LocalDateTime fechaHora;

  @NotBlank
  @Size(min = 3, max = 300)
  @Column(name = "MOTIVO", nullable = false, length = 300)
  private String motivo;

  @Lob
  @Column(name = "INDICACIONES")
  private String indicaciones;

  public Atencion() {}

  public Atencion(Long id, Paciente paciente, Medico medico, LocalDateTime fechaHora, String motivo,
      String indicaciones) {
    this.id = id;
    this.paciente = paciente;
    this.medico = medico;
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

  public Paciente getPaciente() {
    return paciente;
  }

  public void setPaciente(Paciente p) {
    this.paciente = p;
  }

  public Medico getMedico() {
    return medico;
  }

  public void setMedico(Medico m) {
    this.medico = m;
  }

  public LocalDateTime getFechaHora() {
    return fechaHora;
  }

  public void setFechaHora(LocalDateTime f) {
    this.fechaHora = f;
  }

  public String getMotivo() {
    return motivo;
  }

  public void setMotivo(String m) {
    this.motivo = m;
  }

  public String getIndicaciones() {
    return indicaciones;
  }

  public void setIndicaciones(String i) {
    this.indicaciones = i;
  }
}
