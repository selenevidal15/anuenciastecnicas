package mx.gob.tabasco.sa.anuencia.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.Modulo;
import mx.gob.tabasco.sa.anuencia.data.model.User;

@Repository("moduloRepository")
public interface ModuloRepository extends JpaRepository<Modulo, Long>{
	User findByCodigo(String codigo);
}
