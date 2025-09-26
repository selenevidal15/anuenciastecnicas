package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaCopiaOficio;

@Repository("plantillaCopiaOficioRepository")
public interface PlantillaCopiaOficioRepository extends JpaRepository<PlantillaCopiaOficio, Long> {
	List<PlantillaCopiaOficio> findByAnuenciaAndTipo(Anuencia anuencia,String tipo);
}
