package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaLote;

@Repository("anuenciaLoteRepository")
public interface AnuenciaLoteRepository extends JpaRepository<AnuenciaLote, Long> {

	List<AnuenciaLote> findByAnuencia(Anuencia anuencia);

	Optional<AnuenciaLote> findByAnuenciaAndNumeroLote(Anuencia anuencia, Long numero);

	List<AnuenciaLote> findByAnuenciaAndActivo(Anuencia anuencia, Boolean activo);
}
