package com.project.keralty_app.controller;

import com.project.keralty_app.dto.UsuarioDTO;
import com.project.keralty_app.entity.Usuario;
import com.project.keralty_app.security.JwtUtil;
import com.project.keralty_app.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
@Tag(name = "Usuarios", description = "Endpoints para manejo de usuarios")
public class UsuarioController {

	@Autowired
	private UsuarioService usuarioService;

	@Autowired
	private JwtUtil jwtUtil;

	@PostMapping("/registro")
	@Operation(summary = "Registrar usuario", description = "Registra un nuevo usuario en el sistema")
	public ResponseEntity<?> registrarUsuario(@Valid @RequestBody UsuarioDTO usuarioDTO) {
		try {
			Usuario usuario = usuarioService.registrarUsuario(usuarioDTO);

			Map<String, Object> response = new HashMap<>();
			response.put("id", usuario.getId());
			response.put("nombre", usuario.getNombre());
			response.put("apellido", usuario.getApellido());
			response.put("email", usuario.getEmail());
			response.put("message", "Usuario registrado exitosamente");

			return ResponseEntity.ok(response);
		} catch (Exception e) {
			Map<String, String> error = new HashMap<>();
			error.put("error", e.getMessage());
			return ResponseEntity.badRequest().body(error);
		}
	}

	@GetMapping("/{id}")
	@Operation(summary = "Consultar usuario", description = "Consulta un usuario por ID (requiere autenticación)")
	@SecurityRequirement(name = "Bearer Authentication")
	public ResponseEntity<?> consultarUsuario(@PathVariable Long id) {
		try {
			Optional<Usuario> usuario = usuarioService.consultarUsuario(id);
			if (usuario.isPresent()) {
				Usuario u = usuario.get();
				Map<String, Object> response = new HashMap<>();
				response.put("id", u.getId());
				response.put("nombre", u.getNombre());
				response.put("apellido", u.getApellido());
				response.put("documento", u.getDocumento());
				response.put("fechaNacimiento", u.getFechaNacimiento());
				response.put("email", u.getEmail());

				return ResponseEntity.ok(response);
			} else {
				return ResponseEntity.notFound().build();
			}
		} catch (Exception e) {
			Map<String, String> error = new HashMap<>();
			error.put("error", e.getMessage());
			return ResponseEntity.badRequest().body(error);
		}
	}
}