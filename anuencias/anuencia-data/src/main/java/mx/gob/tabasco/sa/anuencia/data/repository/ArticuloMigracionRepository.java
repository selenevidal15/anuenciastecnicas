package mx.gob.tabasco.sa.anuencia.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.gob.tabasco.sa.anuencia.data.model.CatalogoArticulosMigracion;

public interface ArticuloMigracionRepository extends JpaRepository<CatalogoArticulosMigracion,  Long>{

}
