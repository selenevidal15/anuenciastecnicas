package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacionPaquete;
import mx.gob.tabasco.sa.anuencia.data.model.EstatusObservacion;

@Repository("anuenciaObservacionPaqueteRepository")
public interface AnuenciaObservacionPaqueteRepository extends JpaRepository<AnuenciaObservacionPaquete, Long>{
	List<AnuenciaObservacionPaquete> findByAnuencia(Anuencia anuencia); 
	
	Optional<AnuenciaObservacionPaquete> findByAnuenciaAndEstatusObservacion(Anuencia anuencia,EstatusObservacion estatus);
}
