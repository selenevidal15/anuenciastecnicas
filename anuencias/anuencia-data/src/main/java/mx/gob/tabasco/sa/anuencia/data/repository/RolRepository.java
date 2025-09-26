package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.Rol;

@Repository("rolRepository")
public interface RolRepository extends JpaRepository<Rol, Long> {
	Optional<Rol> findByCodigo(String codigo);

	List<Rol> findByActivo(@Param("activo") Boolean activo);
}
