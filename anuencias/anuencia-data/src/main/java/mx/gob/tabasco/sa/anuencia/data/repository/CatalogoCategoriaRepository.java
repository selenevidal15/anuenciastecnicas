package mx.gob.tabasco.sa.anuencia.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.CatalogoCategorias;

@Repository("catalogoCategoriaRepository")
public interface CatalogoCategoriaRepository extends JpaRepository<CatalogoCategorias, Long> {

}
