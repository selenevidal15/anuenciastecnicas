package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoSubCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.PartidaSubCategoria;

@Repository("partidaCategoriaRepository")
public interface PartidaCategoriaRepository extends JpaRepository<PartidaSubCategoria, Long>{
	
	List<PartidaSubCategoria> findByPartida(CatalogoPartidas partida);
	
	List<PartidaSubCategoria> findByPartidaAndActivo(CatalogoPartidas partida, Boolean activo);	
	
	List<PartidaSubCategoria> findBysubcategorias(CatalogoSubCategorias catalogoSubCategorias);

	Optional<PartidaSubCategoria> findBySubcategoriasAndPartida(CatalogoSubCategorias catalogoSubCategorias,
			CatalogoPartidas catalogoPartidas);
}
