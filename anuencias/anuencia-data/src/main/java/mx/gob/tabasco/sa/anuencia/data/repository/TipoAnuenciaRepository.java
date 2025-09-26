package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.TipoAnuencia;

@Repository("tipoAnuenciaRepository")
public interface TipoAnuenciaRepository extends JpaRepository<TipoAnuencia, Long> {
	Optional<TipoAnuencia> findByCodigo(@Param("codigo") String codigo);
}
