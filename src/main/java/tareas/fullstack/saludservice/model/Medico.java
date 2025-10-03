package tareas.fullstack.saludservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "MEDICO",
    uniqueConstraints = @UniqueConstraint(name = "UK_MEDICO_EMAIL", columnNames = "EMAIL"))
public class Medico {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "ID")
  private Long id;

  @NotBlank
  @Size(max = 120)
  @Column(name = "NOMBRE", nullable = false, length = 120)
  private String nombre;

  @NotBlank
  @Size(max = 120)
  @Column(name = "ESPECIALIDAD", nullable = false, length = 120)
  private String especialidad;

  @NotBlank
  @Email
  @Size(max = 150)
  @Column(name = "EMAIL", nullable = false, length = 150)
  private String email;

  public Medico() {}

  public Medico(Long id, String nombre, String especialidad, String email) {
    this.id = id;
    this.nombre = nombre;
    this.especialidad = especialidad;
    this.email = email;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public String getEspecialidad() {
    return especialidad;
  }

  public void setEspecialidad(String especialidad) {
    this.especialidad = especialidad;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }
}
