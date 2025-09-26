package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.Permiso;
import mx.gob.tabasco.sa.anuencia.data.model.Rol;

@Repository("permisoRepository")
public interface PermisoRepository extends JpaRepository<Permiso, Long> {
	List<Permiso> findByRol(@Param("rol") Rol rol);
}
