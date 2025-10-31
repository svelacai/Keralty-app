package com.project.keralty_app.repository;

import com.project.keralty_app.entity.Estudio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EstudioRepository extends JpaRepository<Estudio, Long> {
	@Query("SELECT DISTINCT e FROM Estudio e JOIN FETCH e.usuarios u WHERE u.id = :usuarioId")
	List<Estudio> findByUsuarioId(@Param("usuarioId") Long usuarioId);
}