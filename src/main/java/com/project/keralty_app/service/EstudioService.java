package com.project.keralty_app.service;

import com.project.keralty_app.dto.EstudioDTO;
import com.project.keralty_app.entity.Estudio;
import com.project.keralty_app.entity.Usuario;
import com.project.keralty_app.repository.EstudioRepository;
import com.project.keralty_app.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EstudioService {

	@Autowired
	private EstudioRepository estudioRepository;

	@Autowired
	private UsuarioRepository usuarioRepository;

	public Estudio registrarEstudio(EstudioDTO estudioDTO) {
		Usuario usuario = usuarioRepository.findById(estudioDTO.getUsuarioId())
				.orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

		if (estudioDTO.getFechaInicio().isAfter(estudioDTO.getFechaFin())) {
			throw new RuntimeException("La fecha de inicio no puede ser posterior a la fecha de fin");
		}

		Estudio estudio = new Estudio();
		estudio.setNombre(estudioDTO.getNombre());
		estudio.setFechaInicio(estudioDTO.getFechaInicio());
		estudio.setFechaFin(estudioDTO.getFechaFin());
		Estudio savedEstudio = estudioRepository.save(estudio);
		usuario.getEstudios().add(savedEstudio);
		savedEstudio.getUsuarios().add(usuario);
		usuarioRepository.save(usuario);

		return savedEstudio;
	}

	public List<Estudio> consultarEstudiosPorUsuario(Long usuarioId) {
		if (!usuarioRepository.existsById(usuarioId)) {
			throw new RuntimeException("Usuario no encontrado");
		}
		return estudioRepository.findByUsuarioId(usuarioId);
	}
}