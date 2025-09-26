package mx.gob.tabasco.sa.anuencia.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.CatalogoTipoFirma;

//@Repository("catalogoTipoFirmaRepository")
public interface CatalogoTipoFirmaRepository extends JpaRepository<CatalogoTipoFirma, Long>{
	
	CatalogoTipoFirma findByCodigo(String codigo);
	
}
