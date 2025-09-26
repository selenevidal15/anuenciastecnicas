package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaLote;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumentoRequerido;

@Repository("subCategoriaDocumentoRepository")
public interface SubCategoriaDocumentoRepository extends JpaRepository<SubCategoriaDocumento, Long> {
	
	List<SubCategoriaDocumento> findByAnuenciaLoteAndSubCategoriaDocumentoRequeridoAndBorrado(AnuenciaLote anuenciaLote, SubCategoriaDocumentoRequerido subCategoriaDocumentoRequerido, Boolean borrado);
	
	@Query("SELECT sd FROM SubCategoriaDocumento sd, AnuenciaLote al where al.id = sd.anuenciaLote and al.anuencia= ?1  and sd.borrado = false")
	List<SubCategoriaDocumento> findByAnuenciaAndBorrado(@Param("anuencia") Anuencia anuencia);

}
