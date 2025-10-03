package tareas.fullstack.saludservice.dto.request;

import jakarta.validation.constraints.*;

public class PacienteCreateUpdate {
  @NotBlank
  @Size(max = 120)
  private String nombre;
  @NotBlank
  @Email
  @Size(max = 150)
  private String email;
  @NotNull
  @Min(0)
  @Max(130)
  private Integer edad;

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
