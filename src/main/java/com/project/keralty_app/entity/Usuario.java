package com.project.keralty_app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "usuarios")
public class Usuario {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
	@Size(max = 50)
	@Column(nullable = false, length = 50)
	private String nombre;

	@NotBlank
	@Size(max = 50)
	@Column(nullable = false, length = 50)
	private String apellido;

	@NotBlank
	@Size(max = 20)
	@Column(nullable = false, unique = true, length = 20)
	private String documento;

	@NotNull
	@Column(nullable = false)
	private LocalDate fechaNacimiento;

	@NotBlank
	@Email
	@Size(max = 100)
	@Column(nullable = false, unique = true, length = 100)
	private String email;

	@NotBlank
	@Size(min = 6, max = 100)
	@Column(nullable = false, length = 100)
	@JsonIgnore
	private String password;

	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(name = "estudios_has_usuario", joinColumns = @JoinColumn(name = "usuarios_id"), inverseJoinColumns = @JoinColumn(name = "estudios_id"))
	@JsonIgnore
	private List<Estudio> estudios = new ArrayList<>();

	public Usuario() {
	}

	public Usuario(String nombre, String apellido, String documento, LocalDate fechaNacimiento, String email,
			String password) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.documento = documento;
		this.fechaNacimiento = fechaNacimiento;
		this.email = email;
		this.password = password;
		this.estudios = new ArrayList<>();
	}

	// Getters y Setters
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

	public List<Estudio> getEstudios() {
		return estudios;
	}

	public void setEstudios(List<Estudio> estudios) {
		this.estudios = estudios;
	}
}