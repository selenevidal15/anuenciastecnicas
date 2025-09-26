package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.CabmiArticulo;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoArticulos;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoCabmis;

@Repository("cabmiArticuloRepository")
public interface CabmiArticuloRepository extends JpaRepository<CabmiArticulo, Long>{
	
	List<CabmiArticulo> findByArticuloAndActivo(CatalogoArticulos articulo, Boolean activo);
	
	List<CabmiArticulo> findByCabmiAndActivo(CatalogoCabmis cabmi, Boolean activo);
	

}
