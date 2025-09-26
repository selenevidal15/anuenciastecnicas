package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.CatalogoUnidadMedida;

@Repository("catalogoUnidadMedidaRepository")
public interface CatalogoUnidadMedidaRepository extends JpaRepository<CatalogoUnidadMedida, Long> {
	Optional<CatalogoUnidadMedida> findByCodigoEbs(@Param("codigoEbs") String codigoEbs);

}
