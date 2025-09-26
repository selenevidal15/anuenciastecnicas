package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoEntidades;
import mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.repository.jpa.AnuenciaJpa;

@Repository("anuenciaRepository")
public interface AnuenciaRepository extends JpaRepository<Anuencia, Long>, AnuenciaJpa {

	Integer countByEstatusAnuencia(EstatusAnuencia estatusAnuencia);
	
	Integer countByEstatusAnuenciaAndCatalogoEntidadeAndUsuarioSolicitante(EstatusAnuencia estatusAnuencia, CatalogoEntidades catalogoEntidades, User usuario);
	
	Integer countByEstatusAnuenciaAndCatalogoEntidade(EstatusAnuencia estatusAnuencia, CatalogoEntidades catalogoEntidades);
	
	List<Anuencia> findByEstatusAnuencia(EstatusAnuencia estatusAnuencia);
	
	List<Anuencia> findByCatalogoEntidadeAndUsuarioSolicitante(CatalogoEntidades catalogoEntidades, User usuario);
	
	List<Anuencia> findByEstatusAnuenciaAndCatalogoEntidadeAndUsuarioSolicitante(EstatusAnuencia estatusAnuencia, CatalogoEntidades catalogoEntidades, User usuario);
	
	List<Anuencia> findByEstatusAnuenciaAndCatalogoEntidade(EstatusAnuencia estatusAnuencia, CatalogoEntidades catalogoEntidades);
				   
	List<Anuencia> findByUsuarioSolicitante(User usuarioSolicitante);
	
	Optional<Anuencia> findByHashCadenaOriginalOrHashCadenaOriginalOficio(String hashCadenaOriginal,String hashCadenaOriginalOficio);
	
	//Anuencia findByEstatusAnuenciaAndIdAndNumeroRequisicion(EstatusAnuencia estatusConsulta, Long numeroAnuencia, String numeroRequisicion);
	@Query(value = "SELECT nextval('anuencias_numero_anuencia_seq')", nativeQuery = true)
	Long getNumeroAnuencia();
}
