package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.SubtipoDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.TipoDocumento;

@Repository("subtipoDocumentoRepository")
public interface SubtipoDocumentoRepository extends JpaRepository<SubtipoDocumento, Long> {
	
	List<SubtipoDocumento> findByTipoDocumentoAndActivo(TipoDocumento tipoDocumento, Boolean activo);

}
