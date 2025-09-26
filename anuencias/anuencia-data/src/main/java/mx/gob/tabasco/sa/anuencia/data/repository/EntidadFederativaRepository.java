package mx.gob.tabasco.sa.anuencia.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.EntidadFederativa;

@Repository("entidadFederativaRepository")
public interface EntidadFederativaRepository extends JpaRepository<EntidadFederativa, Long> {

}
