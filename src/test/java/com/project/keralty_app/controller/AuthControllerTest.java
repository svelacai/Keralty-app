package com.project.keralty_app.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.keralty_app.dto.LoginDTO;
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

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AuthController.class)
@Import({ JwtUtil.class, TestSecurityConfig.class })
class AuthControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private UsuarioService usuarioService;

	@MockBean
	private JwtUtil jwtUtil;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	void login_Success() throws Exception {
		LoginDTO loginDTO = new LoginDTO("juan@email.com", "123456");

		when(usuarioService.validarCredenciales("juan@email.com", "123456")).thenReturn(true);
		when(jwtUtil.generateToken("juan@email.com")).thenReturn("mock-jwt-token");

		mockMvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(loginDTO))).andExpect(status().isOk())
				.andExpect(jsonPath("$.token").value("mock-jwt-token"))
				.andExpect(jsonPath("$.message").value("Login exitoso"));
	}

	@Test
	void login_InvalidCredentials() throws Exception {
		LoginDTO loginDTO = new LoginDTO("juan@email.com", "wrongPassword");

		when(usuarioService.validarCredenciales("juan@email.com", "wrongPassword")).thenReturn(false);

		mockMvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(loginDTO))).andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.error").value("Credenciales inválidas"));
	}

	@Test
	void login_InvalidEmail() throws Exception {
		LoginDTO loginDTO = new LoginDTO("invalid-email", "123456");

		mockMvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(loginDTO))).andExpect(status().isBadRequest());
	}

	@Test
	void login_EmptyFields() throws Exception {
		LoginDTO loginDTO = new LoginDTO("", "");

		mockMvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(loginDTO))).andExpect(status().isBadRequest());
	}
}