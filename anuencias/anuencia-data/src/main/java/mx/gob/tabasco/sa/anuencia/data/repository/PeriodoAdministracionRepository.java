package mx.gob.tabasco.sa.anuencia.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.PeriodoAdministracion;

@Repository("periodoAdministracionRepository")
public interface PeriodoAdministracionRepository extends JpaRepository<PeriodoAdministracion, Long> {
	
	PeriodoAdministracion findByActivo(Boolean activo);
	

}
