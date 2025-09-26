package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.CatalogoAreaAdministrativa;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoEntidades;

@Repository("catAreaAdminRepository")
public interface CatAreaAdminRepository extends JpaRepository<CatalogoAreaAdministrativa, Long> {
	Optional<CatalogoAreaAdministrativa> findByCodigo(@Param("codigo") String codigo);

	List<CatalogoAreaAdministrativa> findByCatalogoEntidadesAndNivelAndActivo(CatalogoEntidades entidad, Integer nivel, Boolean activo);

	List<CatalogoAreaAdministrativa> findByNivel(@Param("nivel") Integer nivel);
	
	List<CatalogoAreaAdministrativa> findByNivelAndActivo(Integer nivel, Boolean activo);
}
