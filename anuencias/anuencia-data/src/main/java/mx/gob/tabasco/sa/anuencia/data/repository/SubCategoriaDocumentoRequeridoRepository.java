package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.CatalogoSubCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.Documento;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumentoRequerido;

@Repository("subCategoriaDocumentoRequeridoRepository")
public interface SubCategoriaDocumentoRequeridoRepository extends JpaRepository<SubCategoriaDocumentoRequerido, Long> {

	Optional<SubCategoriaDocumentoRequerido> findByDocumentoAndSubCategoriaAndActivo(Documento documento,
			CatalogoSubCategorias catalogoSubCategorias, boolean b);

}
