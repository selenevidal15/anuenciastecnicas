package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.Date;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.PlantillaOficio;

@Repository("plantillaOficioRepository")
public interface PlantillaOficioRepository extends JpaRepository<PlantillaOficio, Long>{
	Optional<PlantillaOficio> findByTipo(String tipo);

	Optional<PlantillaOficio> 	findTopByFechaInicioVigenciaLessThanEqualAndTipoAndActivoOrderByFechaInicioVigenciaDesc(Date hoy,String tipo, Boolean activo);
	Optional<PlantillaOficio> 	findByFechaInicioVigenciaLessThanEqualAndTipoAndActivoOrderByFechaInicioVigenciaDesc(Date hoy,String tipo, Boolean activo);
	Optional<PlantillaOficio> 	findByFechaInicioVigenciaLessThanEqualAndTipoAndActivo(Date hoy,String tipo, Boolean activo);
	Optional<PlantillaOficio> 	findByFechaInicioVigenciaLessThanEqualAndTipoAndActivoOrderByFechaInicioVigencia(Date hoy,String tipo, Boolean activo);
	
}
