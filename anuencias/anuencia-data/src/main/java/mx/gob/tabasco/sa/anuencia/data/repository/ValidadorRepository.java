package mx.gob.tabasco.sa.anuencia.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.Validador;

@Repository("validadorRepository")
public interface ValidadorRepository extends JpaRepository<Validador, Long>{

}
