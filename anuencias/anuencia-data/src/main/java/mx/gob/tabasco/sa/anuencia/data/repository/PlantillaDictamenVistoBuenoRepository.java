package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.Date;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.PlantillaDictamenVistoBueno;

@Repository("plantillaDictamenVistoBuenoRepository")
public interface PlantillaDictamenVistoBuenoRepository extends JpaRepository<PlantillaDictamenVistoBueno, Long> {
	Optional<PlantillaDictamenVistoBueno> findByTipo(String tipo);
	
	Optional<PlantillaDictamenVistoBueno> 	findTopByFechaInicioVigenciaLessThanEqualAndTipo(Date hoy,String tipo);
}
