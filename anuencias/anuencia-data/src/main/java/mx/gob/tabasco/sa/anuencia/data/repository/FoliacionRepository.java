package mx.gob.tabasco.sa.anuencia.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.Foliacion;
import mx.gob.tabasco.sa.anuencia.data.repository.jpa.FoliacionJpa;

@Repository("foliacionRepository")
public interface FoliacionRepository extends JpaRepository<Foliacion, Long> ,FoliacionJpa{

}
