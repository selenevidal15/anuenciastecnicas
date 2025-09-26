package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia;

@Repository("estatusAnuenciaRepository")
public interface EstatusAnuenciaRepository extends JpaRepository<EstatusAnuencia, Long>{
	Optional<EstatusAnuencia> findByCodigo(@Param("codigo") String codigo);

}
