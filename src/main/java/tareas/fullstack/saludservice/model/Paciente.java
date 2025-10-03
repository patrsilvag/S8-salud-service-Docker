package tareas.fullstack.saludservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "PACIENTE",
    uniqueConstraints = @UniqueConstraint(name = "UK_PACIENTE_EMAIL", columnNames = "EMAIL"))
public class Paciente {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "ID")
  private Long id;

  @NotBlank
  @Size(max = 120)
  @Column(name = "NOMBRE", nullable = false, length = 120)
  private String nombre;

  @NotBlank
  @Email
  @Size(max = 150)
  @Column(name = "EMAIL", nullable = false, length = 150)
  private String email;

  @NotNull
  @Min(0)
  @Max(130)
  @Column(name = "EDAD", nullable = false)
  private Integer edad;

  public Paciente() {}

  public Paciente(Long id, String nombre, String email, Integer edad) {
    this.id = id;
    this.nombre = nombre;
    this.email = email;
    this.edad = edad;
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

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public Integer getEdad() {
    return edad;
  }

  public void setEdad(Integer edad) {
    this.edad = edad;
  }
}
