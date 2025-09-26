package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.CatalogoProyectos;
import mx.gob.tabasco.sa.anuencia.data.model.Ejercicio;

@Repository("catalogoProyectoRepository")
public interface CatalogoProyectoRepository extends JpaRepository<CatalogoProyectos, Long> {
	Collection<CatalogoProyectos> findAllByEjercicio(Ejercicio ejercicio);
}
