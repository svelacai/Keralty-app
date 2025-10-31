package com.project.keralty_app.service;

import com.project.keralty_app.dto.UsuarioDTO;
import com.project.keralty_app.entity.Usuario;
import com.project.keralty_app.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UsuarioService {

	@Autowired
	private UsuarioRepository usuarioRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	public Usuario registrarUsuario(UsuarioDTO usuarioDTO) {
		if (usuarioRepository.existsByEmail(usuarioDTO.getEmail())) {
			throw new RuntimeException("El email ya está registrado");
		}

		if (usuarioRepository.existsByDocumento(usuarioDTO.getDocumento())) {
			throw new RuntimeException("El documento ya está registrado");
		}

		Usuario usuario = new Usuario();
		usuario.setNombre(usuarioDTO.getNombre());
		usuario.setApellido(usuarioDTO.getApellido());
		usuario.setDocumento(usuarioDTO.getDocumento());
		usuario.setFechaNacimiento(usuarioDTO.getFechaNacimiento());
		usuario.setEmail(usuarioDTO.getEmail());
		usuario.setPassword(passwordEncoder.encode(usuarioDTO.getPassword()));

		return usuarioRepository.save(usuario);
	}

	public Optional<Usuario> consultarUsuario(Long id) {
		return usuarioRepository.findById(id);
	}

	public Optional<Usuario> consultarUsuarioPorEmail(String email) {
		return usuarioRepository.findByEmail(email);
	}

	public boolean validarCredenciales(String email, String password) {
		Optional<Usuario> usuario = usuarioRepository.findByEmail(email);
		return usuario.isPresent() && passwordEncoder.matches(password, usuario.get().getPassword());
	}
}