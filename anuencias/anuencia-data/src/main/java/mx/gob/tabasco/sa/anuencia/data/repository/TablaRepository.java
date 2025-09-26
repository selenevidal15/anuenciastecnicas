package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.Tabla;

@Repository("tablaRepository")
public interface TablaRepository extends JpaRepository<Tabla, Long> {
	Optional<Tabla> findByCodigo(String codigo);
}
