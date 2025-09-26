package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.gob.tabasco.sa.anuencia.data.model.CatalogoCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoSubCategorias;

public interface CatalogoSubCategoriaRepository extends JpaRepository<CatalogoSubCategorias, Long> {
	List<CatalogoSubCategorias> findByCategoriaAndActivo(CatalogoCategorias categoria, Boolean activo);
	
	List<CatalogoSubCategorias> findByCategoria(CatalogoCategorias categoria);

	List<CatalogoSubCategorias> findByActivo(Boolean activo);
}
