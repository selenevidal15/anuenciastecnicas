package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumento;

@Repository("anuenciaDocumentoRepository")
public interface AnuenciaDocumentoRepository extends JpaRepository<AnuenciaDocumento, Long> {

	List<AnuenciaDocumento> findByAnuenciaAndBorrado(Anuencia anuencia,Boolean borrado);
}
