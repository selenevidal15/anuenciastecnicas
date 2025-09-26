package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoProyectos;
import mx.gob.tabasco.sa.anuencia.data.model.ProyectoPartida;

@Repository("proyectoPartidaRepository")
public interface ProyectoPartidaRepository extends JpaRepository<ProyectoPartida, Long> {
	List<ProyectoPartida> findByProyectoAndActivo(CatalogoProyectos proyecto, Boolean activo);

	Optional<ProyectoPartida> findByProyectoAndPartida(CatalogoProyectos catalogoProyectos,
			CatalogoPartidas catalogoPartidas);
}
