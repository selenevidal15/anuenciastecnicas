package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumentoRequerido;
import mx.gob.tabasco.sa.anuencia.data.model.Documento;
import mx.gob.tabasco.sa.anuencia.data.model.TipoAnuencia;

@Repository("anuenciaDocumentoRequeridoRepository")
public interface AnuenciaDocumentoRequeridoRepository extends JpaRepository<AnuenciaDocumentoRequerido,Long>{

	Optional<AnuenciaDocumentoRequerido> findByDocumentoAndTipoAnuenciaAndActivo(Documento documento,
			TipoAnuencia tipoAnuencia, boolean b);
	
}
