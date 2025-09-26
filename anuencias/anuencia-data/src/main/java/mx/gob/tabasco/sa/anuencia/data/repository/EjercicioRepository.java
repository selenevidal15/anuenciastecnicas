package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.Ejercicio;

@Repository("ejercicoRepository")
public interface EjercicioRepository extends JpaRepository<Ejercicio, Long>{

	Optional<Ejercicio> findByActivoIsTrue();

}
