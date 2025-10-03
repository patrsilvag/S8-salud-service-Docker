package tareas.fullstack.saludservice.dto.request;

import jakarta.validation.constraints.*;

public class MedicoCreateUpdate {
  @NotBlank
  @Size(max = 120)
  private String nombre;
  @NotBlank
  @Size(max = 120)
  private String especialidad;
  @NotBlank
  @Email
  @Size(max = 150)
  private String email;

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
