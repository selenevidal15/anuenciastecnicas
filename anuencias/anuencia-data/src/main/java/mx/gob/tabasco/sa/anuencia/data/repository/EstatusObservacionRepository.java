package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.EstatusObservacion;

@Repository("estatusObservacionRepository")
public interface EstatusObservacionRepository extends JpaRepository<EstatusObservacion, Long> {
	Optional<EstatusObservacion> findByCodigo(String codigo);

}
