package com.project.keralty_app.repository;

import com.project.keralty_app.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
	Optional<Usuario> findByEmail(String email);

	Optional<Usuario> findByDocumento(String documento);

	boolean existsByEmail(String email);

	boolean existsByDocumento(String documento);
}