package mx.gob.tabasco.sa.anuencia.service;

import java.math.BigDecimal;
import java.net.UnknownHostException;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.bean.BandejaAnuencia;
import mx.gob.tabasco.sa.anuencia.data.bean.FirmaHash;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoAreaAdministrativaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoEntidadesDto;
import mx.gob.tabasco.sa.anuencia.data.dto.EstatusAnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ProcesoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ProcesoNodoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.TipoAnuenciaDto;

public interface AnuenciaService {

	AnuenciaDto guardarAnuencia(AnuenciaDto anuenciaDto) throws SQLException;

	AnuenciaDto actualizarAnuencia(Long id_anuencia, AnuenciaDto anuenciaDto) throws UnknownHostException;

	List<BandejaAnuencia> listaAnuencia();
	
	List<AnuenciaDto> listAnuencia();

	List<EstatusAnuenciaDto> listEstatusAnuencia();

	List<TipoAnuenciaDto> listTipoAnuencia();

	List<CatalogoEntidadesDto> listEntidades();

	List<CatalogoAreaAdministrativaDto> listCatAreaAdmin();

	AnuenciaDto getAnuenciaById(Long id_anuencia);
	
	AnuenciaDto generarHashAnuencia(long id_anuencia, AnuenciaDto anuenciaDto);

	AnuenciaDto calificarAnuencia(long id_anuencia, AnuenciaDto anuenciaDto, String codigoUsuario);
	
	AnuenciaDto validarParaFirma(long id_anuencia, AnuenciaDto anuenciaDto, String codigoUsuario);
	
	AnuenciaDto firmarDictamen(long id_anuencia, AnuenciaDto anuenciaDto, String codigoUsuario);

	AnuenciaDto autorizarAnuencia(long id_anuencia, AnuenciaDto anuenciaDto, String codigoUsuario);

	ProcesoDto afectarEstatusAnuencia(long id_anuencia, ProcesoNodoDto procesoNodoDto, String codigoUsuario);

	Integer countByEstatus(String codigoEstatus, String Usuario);

	List<BandejaAnuencia> findByEstatusSql(String codigoEstatus, String codigoEntidad, String usuario);
	
	List<AnuenciaDto> findByEstatus(String codigoEstatus, String codigoEntidad, String usuario);

	AnuenciaDto cloneVistoBuenoToDictamenTecnico(Long idAnuencia, Long idProceso);

	List<BandejaAnuencia> searchSql(String fechaInicio, String fechaFin, Long numero, String folio, Long idEstatus, Long idTipo,
			Long idEntidad, Long idusuarioSolicitante, Long idunidadAdministrativa, String descripcion,
			String justificacion, BigDecimal montoInicial, BigDecimal montoFinal, Boolean isSolicitante,
			String fechaAutorizacionInicio, String fechaAutorizacionFin);
		
	List<AnuenciaDto> search(Date fechaInicio, Date fechaFin, Long numero, String folio, Long idEstatus, Long idTipo,
			Long idEntidad, Long idusuarioSolicitante, Long idunidadAdministrativa, String descripcion,
			String justificacion, BigDecimal montoInicial, BigDecimal montoFinal, Boolean isSolicitante);

	AnuenciaDto cancelarAnuencia(Long id_anuencia);

	List<BandejaAnuencia> findByEntidadSql(Long idEntidad, String usuario);
	
	List<AnuenciaDto> findByEntidad(Long idEntidad, String usuario);

	List<CatalogoAreaAdministrativaDto> listCatAreaAdminPorEntidad(Long idEntidad);
	
	AnuenciaDto finalizarAnuencia(Long id_anuencia, AnuenciaDto anuenciaDto) throws UnknownHostException;

	List<BandejaAnuencia> listaFiltroAnuenciaUsuarioSql(String usuario);
	
	List<AnuenciaDto> listaFiltroAnuenciaUsuario(String usuario);
	
	//AnuenciaDto clonarByDesValidar(long id_anuencia, AnuenciaDto anuenciaDto, String usuario) /*throws UnknownHostException*/;
	
	AnuenciaDto desValidarAnuencia(long id_anuencia, AnuenciaDto anuenciaDto) throws UnknownHostException;
	
	AnuenciaDto consultarAnuencia(Long numeroAnuencia, String numeroRequisicion);
	
	AnuenciaDto getAnuenciaByHash(String id_anuencia);
	
	AnuenciaDto firmaHashMasivo(long id_anuencia, FirmaHash firmasHash, String tipoFirma)	throws UnknownHostException;
}
