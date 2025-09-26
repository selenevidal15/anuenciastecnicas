package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.Flujo;

@Repository("flujoRepository")
public interface FlujoRepository extends JpaRepository<Flujo, Long> {
	Optional<Flujo> findByCodigo(@Param("codigo") String codigo);

	List<Flujo> findByActivo(@Param("activo") Boolean activo);
}
