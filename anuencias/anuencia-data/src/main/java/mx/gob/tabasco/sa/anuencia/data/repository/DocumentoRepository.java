package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.Documento;

@Repository("documentoRepository")
public interface DocumentoRepository extends JpaRepository<Documento, Long> {
	List<Documento> findByActivo(Boolean activo);
}
