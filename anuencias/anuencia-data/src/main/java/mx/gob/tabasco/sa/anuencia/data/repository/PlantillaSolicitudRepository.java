package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.Date;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.PlantillaSolicitud;

@Repository("plantillaSolicitudRepository")
public interface PlantillaSolicitudRepository extends JpaRepository<PlantillaSolicitud, Long> {
	Optional<PlantillaSolicitud> findByTipo(String tipo);	

	Optional<PlantillaSolicitud> 	findTopByFechaInicioVigenciaLessThanEqualAndTipoAndActivoOrderByFechaInicioVigenciaDesc(Date hoy,String tipo, Boolean activo);
		
}
