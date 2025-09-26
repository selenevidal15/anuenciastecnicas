package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.gob.tabasco.sa.anuencia.data.model.CatalogoSubCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoUnidadMedida;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaUnidadMedida;

public interface SubCategoriaUnidadRepository extends JpaRepository<SubCategoriaUnidadMedida, Long>{
	List<SubCategoriaUnidadMedida> findBySubcategoria(CatalogoSubCategorias catalogoSubCategorias);
	
	Optional<SubCategoriaUnidadMedida> findBySubcategoriaAndUnidaMedida(CatalogoSubCategorias catalogoSubCategorias
			, CatalogoUnidadMedida catalogoUnidad);
	
	List<SubCategoriaUnidadMedida> findBySubcategoriaAndActivo(CatalogoSubCategorias catalogoSubCategorias, Boolean activo);
	
	

}
