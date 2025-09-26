package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.EntidadFederativa;
import mx.gob.tabasco.sa.anuencia.data.model.Municipio;

@Repository("municipioRepository")
public interface MunicipioRepository extends JpaRepository<Municipio, Long> {
	List<Municipio> findByEntidadFederativa(EntidadFederativa entidadFederativa);
}
