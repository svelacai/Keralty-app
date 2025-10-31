package com.project.keralty_app.controller;

import com.project.keralty_app.dto.EstudioDTO;
import com.project.keralty_app.entity.Estudio;
import com.project.keralty_app.entity.Usuario;
import com.project.keralty_app.service.EstudioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/estudios")
@CrossOrigin(origins = "*")
@Tag(name = "Estudios", description = "Endpoints para manejo de estudios")
public class EstudioController {

    @Autowired
    private EstudioService estudioService;

    @PostMapping("/registro")
    @Operation(summary = "Registrar estudio", description = "Registra un nuevo estudio para un usuario (requiere autenticacion)")
    @SecurityRequirement(name = "Bearer Authentication")
    public ResponseEntity<?> registrarEstudio(@Valid @RequestBody EstudioDTO estudioDTO) {
        try {
            Estudio estudio = estudioService.registrarEstudio(estudioDTO);

            Map<String, Object> response = new HashMap<>();
            response.put("id", estudio.getId());
            response.put("nombre", estudio.getNombre());
            response.put("fechaInicio", estudio.getFechaInicio());
            response.put("fechaFin", estudio.getFechaFin());
            response.put("horas", estudio.getHoras());
            response.put("usuarioIds", estudio.getUsuarios().isEmpty() ? 
                java.util.Collections.singletonList(estudioDTO.getUsuarioId()) : 
                estudio.getUsuarios().stream().map(Usuario::getId).toList());
            response.put("message", "Estudio registrado exitosamente");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @GetMapping("/usuario/{usuarioId}")
    @Operation(summary = "Consultar estudios por usuario", description = "Consulta todos los estudios de un usuario (requiere autenticacion)")
    @SecurityRequirement(name = "Bearer Authentication")
    public ResponseEntity<?> consultarEstudiosPorUsuario(@PathVariable Long usuarioId) {
        try {
            List<Estudio> estudios = estudioService.consultarEstudiosPorUsuario(usuarioId);
            return ResponseEntity.ok(estudios);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
}