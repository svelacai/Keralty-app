package com.project.keralty_app.controller;

import com.project.keralty_app.dto.LoginDTO;
import com.project.keralty_app.security.JwtUtil;
import com.project.keralty_app.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
@Tag(name = "Autenticación", description = "Endpoints para autenticación de usuarios")
public class AuthController {

	@Autowired
	private UsuarioService usuarioService;

	@Autowired
	private JwtUtil jwtUtil;

	@PostMapping("/login")
	@Operation(summary = "Iniciar sesión", description = "Autentica un usuario y retorna un token JWT")
	public ResponseEntity<?> login(@Valid @RequestBody LoginDTO loginDTO) {
		try {
			if (usuarioService.validarCredenciales(loginDTO.getEmail(), loginDTO.getPassword())) {
				String token = jwtUtil.generateToken(loginDTO.getEmail());

				Map<String, Object> response = new HashMap<>();
				response.put("token", token);
				response.put("message", "Login exitoso");

				return ResponseEntity.ok(response);
			} else {
				Map<String, String> error = new HashMap<>();
				error.put("error", "Credenciales inválidas");
				return ResponseEntity.badRequest().body(error);
			}
		} catch (Exception e) {
			Map<String, String> error = new HashMap<>();
			error.put("error", "Error en el login: " + e.getMessage());
			return ResponseEntity.badRequest().body(error);
		}
	}
}