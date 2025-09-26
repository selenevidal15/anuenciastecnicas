package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.Tabla;
import mx.gob.tabasco.sa.anuencia.data.model.TablaColumna;

@Repository("tablaColumnaRepository")
public interface TablaColumnaRepository extends JpaRepository<TablaColumna, Long> {
	List<TablaColumna> findByTabla(Tabla tabla);

	Optional<TablaColumna> findByTablaAndColumna(Tabla tabla, String columna);
}
