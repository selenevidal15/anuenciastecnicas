package mx.gob.tabasco.sa.anuencia.data.repository.jpa;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoAreaAdministrativa;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoEntidades;
import mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia;
import mx.gob.tabasco.sa.anuencia.data.model.TipoAnuencia;
import mx.gob.tabasco.sa.anuencia.data.model.User;

public interface AnuenciaJpa {
	List<Anuencia> search(Date fechaInicio, Date fechaFin, Long numero, String folio, EstatusAnuencia estatus, TipoAnuencia tipo,
			CatalogoEntidades entidad, User usuarioSolicitante, CatalogoAreaAdministrativa areaAdministrativa, String descripcion, 
			String justificacion,BigDecimal montoInicial,BigDecimal montoFinal, Boolean isSolicitante);
	
	Integer countFolio(CatalogoEntidades entidadSolicitante, TipoAnuencia tipoAnuencia);
	
	Optional<Anuencia> consultarAnuencia(EstatusAnuencia estatus, Long numeroAnuencia, String numeroRequisicion);
}
