package com.project.keralty_app.service;

import com.project.keralty_app.dto.UsuarioDTO;
import com.project.keralty_app.entity.Usuario;
import com.project.keralty_app.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

	@Mock
	private UsuarioRepository usuarioRepository;

	@Mock
	private PasswordEncoder passwordEncoder;

	@InjectMocks
	private UsuarioService usuarioService;

	private UsuarioDTO usuarioDTO;
	private Usuario usuario;

	@BeforeEach
	void setUp() {
		usuarioDTO = new UsuarioDTO("Juan", "Pérez", "12345678", LocalDate.of(1990, 5, 15), "juan@email.com", "123456");

		usuario = new Usuario("Juan", "Pérez", "12345678", LocalDate.of(1990, 5, 15), "juan@email.com",
				"encodedPassword");
		usuario.setId(1L);
	}

	@Test
	void registrarUsuario_Success() {
		when(usuarioRepository.existsByEmail(usuarioDTO.getEmail())).thenReturn(false);
		when(usuarioRepository.existsByDocumento(usuarioDTO.getDocumento())).thenReturn(false);
		when(passwordEncoder.encode(usuarioDTO.getPassword())).thenReturn("encodedPassword");
		when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

		Usuario result = usuarioService.registrarUsuario(usuarioDTO);

		assertNotNull(result);
		assertEquals("Juan", result.getNombre());
		assertEquals("juan@email.com", result.getEmail());
		verify(usuarioRepository).save(any(Usuario.class));
	}

	@Test
	void registrarUsuario_EmailExists_ThrowsException() {
		when(usuarioRepository.existsByEmail(usuarioDTO.getEmail())).thenReturn(true);

		RuntimeException exception = assertThrows(RuntimeException.class,
				() -> usuarioService.registrarUsuario(usuarioDTO));

		assertEquals("El email ya está registrado", exception.getMessage());
	}

	@Test
	void registrarUsuario_DocumentoExists_ThrowsException() {
		when(usuarioRepository.existsByEmail(usuarioDTO.getEmail())).thenReturn(false);
		when(usuarioRepository.existsByDocumento(usuarioDTO.getDocumento())).thenReturn(true);

		RuntimeException exception = assertThrows(RuntimeException.class,
				() -> usuarioService.registrarUsuario(usuarioDTO));

		assertEquals("El documento ya está registrado", exception.getMessage());
	}

	@Test
	void consultarUsuario_Success() {
		when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));

		Optional<Usuario> result = usuarioService.consultarUsuario(1L);

		assertTrue(result.isPresent());
		assertEquals("Juan", result.get().getNombre());
	}

	@Test
	void consultarUsuario_NotFound() {
		when(usuarioRepository.findById(1L)).thenReturn(Optional.empty());

		Optional<Usuario> result = usuarioService.consultarUsuario(1L);

		assertFalse(result.isPresent());
	}

	@Test
	void validarCredenciales_Success() {
		when(usuarioRepository.findByEmail("juan@email.com")).thenReturn(Optional.of(usuario));
		when(passwordEncoder.matches("123456", "encodedPassword")).thenReturn(true);

		boolean result = usuarioService.validarCredenciales("juan@email.com", "123456");

		assertTrue(result);
	}

	@Test
	void validarCredenciales_InvalidPassword() {
		when(usuarioRepository.findByEmail("juan@email.com")).thenReturn(Optional.of(usuario));
		when(passwordEncoder.matches("wrongPassword", "encodedPassword")).thenReturn(false);

		boolean result = usuarioService.validarCredenciales("juan@email.com", "wrongPassword");

		assertFalse(result);
	}

	@Test
	void validarCredenciales_UserNotFound() {
		when(usuarioRepository.findByEmail("juan@email.com")).thenReturn(Optional.empty());

		boolean result = usuarioService.validarCredenciales("juan@email.com", "123456");

		assertFalse(result);
	}
}