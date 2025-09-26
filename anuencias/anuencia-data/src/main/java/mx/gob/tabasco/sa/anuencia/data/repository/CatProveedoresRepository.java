package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.CatProveedores;
import mx.gob.tabasco.sa.anuencia.data.repository.jpa.CatProveedorJpa;

@Repository("catProveedoresRepository")
public interface CatProveedoresRepository extends JpaRepository<CatProveedores, Long> , CatProveedorJpa{
	Optional<CatProveedores> findByRfc(@Param("rfc") String rfc);
}
