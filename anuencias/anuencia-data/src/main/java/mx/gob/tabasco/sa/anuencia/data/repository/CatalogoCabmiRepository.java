package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoCabmis;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;

public interface CatalogoCabmiRepository extends JpaRepository<CatalogoCabmis,  Long>{

	List<CatalogoCabmis> findByPartidaAndActivo(CatalogoPartidas partida, Boolean activo);

	List<CatalogoCabmis> findByPartidaIsNotNull();
	
	Optional<CatalogoCabmis> findByCodigoCabmi(String codigoCabmi);
	
}
