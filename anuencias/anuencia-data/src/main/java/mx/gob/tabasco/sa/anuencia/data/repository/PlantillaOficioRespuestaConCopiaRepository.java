package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.PlantillaOficio;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaOficioRespuestaConCopia;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaSolicitud;

@Repository("plantillaOficioRespuestaConCopiaRepository")
public interface PlantillaOficioRespuestaConCopiaRepository extends JpaRepository<PlantillaOficioRespuestaConCopia, Long> {
	// Optional<PlantillaOficioRespuestaConCopia> findByPlantillaOficio(PlantillaOficio oficio);
	List<PlantillaOficioRespuestaConCopia> findByPlantillaOficioOrderByOrdenAsc(PlantillaOficio oficio);
	
	List<PlantillaOficioRespuestaConCopia> findByPlantillaSolicitud(PlantillaSolicitud solicitud);
}
