package com.project.keralty_app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "estudios")
public class Estudio {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
	@Size(max = 100)
	@Column(nullable = false, length = 100)
	private String nombre;

	@NotNull
	@Column(nullable = false)
	private LocalDate fechaInicio;

	@NotNull
	@Column(nullable = false)
	private LocalDate fechaFin;

	@Column(nullable = false)
	private Integer horas;

	@ManyToMany(mappedBy = "estudios", fetch = FetchType.LAZY)
	@JsonIgnore
	private List<Usuario> usuarios = new ArrayList<>();

	public Estudio() {
	}

	public Estudio(String nombre, LocalDate fechaInicio, LocalDate fechaFin) {
		this.nombre = nombre;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.usuarios = new ArrayList<>();
		this.horas = calcularHoras();
	}

	@PrePersist
	@PreUpdate
	private void calcularHorasAutomaticamente() {
		this.horas = calcularHoras();
	}

	private Integer calcularHoras() {
		if (fechaInicio == null || fechaFin == null)
			return 0;

		int diasHabiles = 0;
		LocalDate fecha = fechaInicio;

		while (!fecha.isAfter(fechaFin)) {
			if (fecha.getDayOfWeek().getValue() <= 5) {
				diasHabiles++;
			}
			fecha = fecha.plusDays(1);
		}

		return diasHabiles * 3;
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

	public LocalDate getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(LocalDate fechaInicio) {
		this.fechaInicio = fechaInicio;
		this.horas = calcularHoras();
	}

	public LocalDate getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(LocalDate fechaFin) {
		this.fechaFin = fechaFin;
		this.horas = calcularHoras();
	}

	public Integer getHoras() {
		return horas;
	}

	public void setHoras(Integer horas) {
		this.horas = horas;
	}

	public List<Usuario> getUsuarios() {
		return usuarios;
	}

	public void setUsuarios(List<Usuario> usuarios) {
		this.usuarios = usuarios;
	}
}