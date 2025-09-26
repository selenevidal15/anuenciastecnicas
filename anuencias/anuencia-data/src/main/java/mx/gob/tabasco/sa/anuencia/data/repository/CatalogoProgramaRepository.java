package mx.gob.tabasco.sa.anuencia.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPrograma;

@Repository("catalogoProgramaRepository")
public interface CatalogoProgramaRepository extends JpaRepository<CatalogoPrograma, Long>{

}
