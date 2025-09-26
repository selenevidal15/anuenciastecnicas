package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaConCopia;

public interface AnuenciaConCopiaRepository extends JpaRepository<AnuenciaConCopia, Long> {
	List<AnuenciaConCopia> findByAnuencia(Anuencia anuencia);
}
