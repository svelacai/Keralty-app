package com.project.keralty_app.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.keralty_app.dto.UsuarioDTO;
import com.project.keralty_app.entity.Usuario;
import com.project.keralty_app.security.JwtUtil;
import com.project.keralty_app.service.UsuarioService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import com.project.keralty_app.config.TestSecurityConfig;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UsuarioController.class)
@Import({ JwtUtil.class, TestSecurityConfig.class })
class UsuarioControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private UsuarioService usuarioService;

	@MockBean
	private JwtUtil jwtUtil;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	void registrarUsuario_Success() throws Exception {
		UsuarioDTO usuarioDTO = new UsuarioDTO("Juan", "Pérez", "12345678", LocalDate.of(1990, 5, 15), "juan@email.com",
				"123456");

		Usuario usuario = new Usuario("Juan", "Pérez", "12345678", LocalDate.of(1990, 5, 15), "juan@email.com",
				"encodedPassword");
		usuario.setId(1L);

		when(usuarioService.registrarUsuario(any(UsuarioDTO.class))).thenReturn(usuario);

		mockMvc.perform(post("/api/usuarios/registro").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(usuarioDTO))).andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(1)).andExpect(jsonPath("$.nombre").value("Juan"))
				.andExpect(jsonPath("$.email").value("juan@email.com"))
				.andExpect(jsonPath("$.message").value("Usuario registrado exitosamente"));
	}

	@Test
	void registrarUsuario_EmailExists() throws Exception {
		UsuarioDTO usuarioDTO = new UsuarioDTO("Juan", "Pérez", "12345678", LocalDate.of(1990, 5, 15), "juan@email.com",
				"123456");

		when(usuarioService.registrarUsuario(any(UsuarioDTO.class)))
				.thenThrow(new RuntimeException("El email ya está registrado"));

		mockMvc.perform(post("/api/usuarios/registro").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(usuarioDTO))).andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.error").value("El email ya está registrado"));
	}

	@Test
	void consultarUsuario_Success() throws Exception {
		Usuario usuario = new Usuario("Juan", "Pérez", "12345678", LocalDate.of(1990, 5, 15), "juan@email.com",
				"encodedPassword");
		usuario.setId(1L);

		when(jwtUtil.validateToken("valid-token")).thenReturn(true);
		when(usuarioService.consultarUsuario(1L)).thenReturn(Optional.of(usuario));

		mockMvc.perform(get("/api/usuarios/1").header("Authorization", "Bearer valid-token")).andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(1)).andExpect(jsonPath("$.nombre").value("Juan"))
				.andExpect(jsonPath("$.email").value("juan@email.com"));
	}

}