package com.project.keralty_app.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class UsuarioDTO {

	@NotBlank(message = "El nombre es obligatorio")
	@Size(max = 50, message = "El nombre no puede exceder 50 caracteres")
	private String nombre;

	@NotBlank(message = "El apellido es obligatorio")
	@Size(max = 50, message = "El apellido no puede exceder 50 caracteres")
	private String apellido;

	@NotBlank(message = "El documento es obligatorio")
	@Size(max = 20, message = "El documento no puede exceder 20 caracteres")
	private String documento;

	@NotNull(message = "La fecha de nacimiento es obligatoria")
	private LocalDate fechaNacimiento;

	@NotBlank(message = "El email es obligatorio")
	@Email(message = "El email debe tener un formato válido")
	@Size(max = 100, message = "El email no puede exceder 100 caracteres")
	private String email;

	@NotBlank(message = "La contraseña es obligatoria")
	@Size(min = 6, max = 100, message = "La contraseña debe tener entre 6 y 100 caracteres")
	private String password;

	public UsuarioDTO() {
	}

	public UsuarioDTO(String nombre, String apellido, String documento, LocalDate fechaNacimiento, String email,
			String password) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.documento = documento;
		this.fechaNacimiento = fechaNacimiento;
		this.email = email;
		this.password = password;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getDocumento() {
		return documento;
	}

	public void setDocumento(String documento) {
		this.documento = documento;
	}

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}