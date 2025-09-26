package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.CatalogoEntidades;

@Repository("catalogoEntidadesRepository")
public interface CatalogoEntidadesRepository extends JpaRepository<CatalogoEntidades, Long>  {
	Optional<CatalogoEntidades> findByCodigo(@Param("codigo") String codigo);
}
