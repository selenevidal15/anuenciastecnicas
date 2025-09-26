package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

import mx.gob.tabasco.sa.anuencia.data.model.CatalogoArticulos;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CatalogoArticuloRepository extends JpaRepository<CatalogoArticulos,  Long>{
	
	List<CatalogoArticulos> findByPartidaAndActivo(CatalogoPartidas partida, Boolean activo);
	
	List<CatalogoArticulos> findByPartidaAndEbsOracleAndActivo(CatalogoPartidas partida, String ebsOracle, Boolean activo);
	
	CatalogoArticulos findByCodigoArticulo(String codigoArticulo);
		
	@Query("SELECT ca FROM CatalogoArticulos ca WHERE ca.partida=?1 and (ca.ebsOracle = ?2 or ca.ebsOracle = '0') and ca.activo = true")
	List<CatalogoArticulos> findByPartidaAndEbsOracleOrEbsOracleAndActivo(@Param("partida") CatalogoPartidas partida, @Param("ebsOracle") String ebsOracle);
		
	@Modifying
	@Query("update CatalogoArticulos ca set ca.activo = false where ca.codigoArticulo not in (select codigoArticulo from CatalogoArticulosMigracion)")
	void desactivateArticulosNotMigrated();

}
