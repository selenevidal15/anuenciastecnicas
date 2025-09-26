package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacion;
import mx.gob.tabasco.sa.anuencia.data.model.EstatusObservacion;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumento;
import mx.gob.tabasco.sa.anuencia.data.repository.jpa.AnuenciaObservacionJpa;

@Repository("anuenciaObservacionRepository")
public interface AnuenciaObservacionRepository
		extends JpaRepository<AnuenciaObservacion, Long>, AnuenciaObservacionJpa {
	List<AnuenciaObservacion> findByAnuenciaDocumento(AnuenciaDocumento documento);

	List<AnuenciaObservacion> findBySubCatDocumento(SubCategoriaDocumento subCatDocumento);
	
	List<AnuenciaObservacion> findByAnuenciaAndEstatusObservacion(Anuencia anuencia, EstatusObservacion estatusObservacion);
}
