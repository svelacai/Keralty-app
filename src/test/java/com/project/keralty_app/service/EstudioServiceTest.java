package com.project.keralty_app.service;

import com.project.keralty_app.dto.EstudioDTO;
import com.project.keralty_app.entity.Estudio;
import com.project.keralty_app.entity.Usuario;
import com.project.keralty_app.repository.EstudioRepository;
import com.project.keralty_app.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EstudioServiceTest {

	@Mock
	private EstudioRepository estudioRepository;

	@Mock
	private UsuarioRepository usuarioRepository;

	@InjectMocks
	private EstudioService estudioService;

	private EstudioDTO estudioDTO;
	private Usuario usuario;
	private Estudio estudio;

	@BeforeEach
	void setUp() {
		usuario = new Usuario("Juan", "Pérez", "12345678", LocalDate.of(1990, 5, 15), "juan@email.com", "password");
		usuario.setId(1L);

		estudioDTO = new EstudioDTO("Curso Java", LocalDate.of(2024, 1, 15), LocalDate.of(2024, 1, 19), 1L);

		estudio = new Estudio("Curso Java", LocalDate.of(2024, 1, 15), LocalDate.of(2024, 1, 19));
		estudio.setId(1L);
	}

	@Test
	void registrarEstudio_Success() {
		when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
		when(estudioRepository.save(any(Estudio.class))).thenReturn(estudio);
		when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

		Estudio result = estudioService.registrarEstudio(estudioDTO);

		assertNotNull(result);
		assertEquals("Curso Java", result.getNombre());
		assertEquals(15, result.getHoras()); // 5 días hábiles * 3 horas
		verify(estudioRepository).save(any(Estudio.class));
	}

	@Test
	void registrarEstudio_FechaInicioAfterFechaFin_ThrowsException() {
		EstudioDTO invalidDTO = new EstudioDTO("Curso Java", LocalDate.of(2024, 1, 20), LocalDate.of(2024, 1, 15), 1L);

		when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));

		RuntimeException exception = assertThrows(RuntimeException.class,
				() -> estudioService.registrarEstudio(invalidDTO));

		assertEquals("La fecha de inicio no puede ser posterior a la fecha de fin", exception.getMessage());
	}

	@Test
	void consultarEstudiosPorUsuario_Success() {
		List<Estudio> estudios = Arrays.asList(estudio);
		when(usuarioRepository.existsById(1L)).thenReturn(true);
		when(estudioRepository.findByUsuarioId(1L)).thenReturn(estudios);

		List<Estudio> result = estudioService.consultarEstudiosPorUsuario(1L);

		assertNotNull(result);
		assertEquals(1, result.size());
		assertEquals("Curso Java", result.get(0).getNombre());
	}

}