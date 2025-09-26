package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.TipoObservacion;

@Repository("tipoObservacionRepository")
public interface TipoObservacionRepository extends JpaRepository<TipoObservacion, Long>{
	Optional<TipoObservacion> findByCodigo(String codigo);
}
