package com.project.keralty_app.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.keralty_app.dto.EstudioDTO;
import com.project.keralty_app.entity.Estudio;
import com.project.keralty_app.entity.Usuario;
import com.project.keralty_app.security.JwtUtil;
import com.project.keralty_app.service.EstudioService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import com.project.keralty_app.config.TestSecurityConfig;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EstudioController.class)
@Import({ JwtUtil.class, TestSecurityConfig.class })
class EstudioControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private EstudioService estudioService;

	@MockBean
	private JwtUtil jwtUtil;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	void registrarEstudio_Success() throws Exception {
		EstudioDTO estudioDTO = new EstudioDTO("Curso Java", LocalDate.of(2024, 1, 15), LocalDate.of(2024, 1, 19), 1L);

		Usuario usuario = new Usuario("Juan", "Pérez", "12345678", LocalDate.of(1990, 5, 15), "juan@email.com",
				"password");
		usuario.setId(1L);

		Estudio estudio = new Estudio("Curso Java", LocalDate.of(2024, 1, 15), LocalDate.of(2024, 1, 19));
		estudio.setId(1L);

		when(jwtUtil.validateToken("valid-token")).thenReturn(true);
		when(estudioService.registrarEstudio(any(EstudioDTO.class))).thenReturn(estudio);

		mockMvc.perform(post("/api/estudios/registro").header("Authorization", "Bearer valid-token")
				.contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(estudioDTO)))
				.andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1))
				.andExpect(jsonPath("$.nombre").value("Curso Java")).andExpect(jsonPath("$.horas").value(15))
				.andExpect(jsonPath("$.usuarioIds[0]").value(1))
				.andExpect(jsonPath("$.message").value("Estudio registrado exitosamente"));
	}

	@Test
	void consultarEstudiosPorUsuario_Success() throws Exception {
		Usuario usuario = new Usuario("Juan", "Pérez", "12345678", LocalDate.of(1990, 5, 15), "juan@email.com",
				"password");
		usuario.setId(1L);

		Estudio estudio = new Estudio("Curso Java", LocalDate.of(2024, 1, 15), LocalDate.of(2024, 1, 19));
		estudio.setId(1L);

		List<Estudio> estudios = Arrays.asList(estudio);

		when(jwtUtil.validateToken("valid-token")).thenReturn(true);
		when(estudioService.consultarEstudiosPorUsuario(1L)).thenReturn(estudios);

		mockMvc.perform(get("/api/estudios/usuario/1").header("Authorization", "Bearer valid-token"))
				.andExpect(status().isOk()).andExpect(jsonPath("$[0].id").value(1))
				.andExpect(jsonPath("$[0].nombre").value("Curso Java"));
	}

}