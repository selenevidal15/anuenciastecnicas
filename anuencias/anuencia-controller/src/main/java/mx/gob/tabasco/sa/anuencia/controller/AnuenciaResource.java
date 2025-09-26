package mx.gob.tabasco.sa.anuencia.controller;

import java.math.BigDecimal;
import java.net.UnknownHostException;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.bean.BandejaAnuencia;
import mx.gob.tabasco.sa.anuencia.data.bean.FirmaHash;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatProveedoresDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoAreaAdministrativaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoEntidadesDto;
import mx.gob.tabasco.sa.anuencia.data.dto.EstatusAnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ProcesoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ProcesoNodoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.TipoAnuenciaDto;
import mx.gob.tabasco.sa.anuencia.service.impl.AnuenciaServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.impl.ProveedorServiceImpl;

@RestController
@RequestMapping("/api/anuencia")
public class AnuenciaResource {

	@Autowired
	AnuenciaServiceImpl anuenciaServiceImpl;

	@Autowired
	ProveedorServiceImpl proveedorServiceImpl;

	@PostMapping()
	public AnuenciaDto guardarAnuencia(@RequestBody AnuenciaDto anuenciaDto) {
		return anuenciaServiceImpl.guardarAnuencia(anuenciaDto);
	}

	@PutMapping("/{id_anuencia}")
	public AnuenciaDto actualizarAnuencia(@PathVariable("id_anuencia") long id_anuencia,
			@RequestBody AnuenciaDto anuenciaDto) throws UnknownHostException {

		return anuenciaServiceImpl.actualizarAnuencia(id_anuencia, anuenciaDto);
	}

	@PutMapping("/calificar/{id_anuencia}")
	public AnuenciaDto calificarAnuencia(@PathVariable("id_anuencia") long id_anuencia,
			@RequestParam("codigoUsuario") String codigoUsuario, @RequestBody AnuenciaDto anuenciaDto) {

		return anuenciaServiceImpl.calificarAnuencia(id_anuencia, anuenciaDto, codigoUsuario);
	}
	
	@PutMapping("/validarParaFirma/{id_anuencia}")
	public AnuenciaDto validarParaFirma(@PathVariable("id_anuencia") long id_anuencia,
			@RequestParam("codigoUsuario") String codigoUsuario, @RequestBody AnuenciaDto anuenciaDto) {
		return anuenciaServiceImpl.validarParaFirma(id_anuencia, anuenciaDto, codigoUsuario);
	}
	
	@PutMapping("/firmarDictamen/{id_anuencia}")
	public AnuenciaDto firmarDictamen(@PathVariable("id_anuencia") long id_anuencia,
			@RequestParam("codigoUsuario") String codigoUsuario, @RequestBody AnuenciaDto anuenciaDto) {
		return anuenciaServiceImpl.firmarDictamen(id_anuencia, anuenciaDto, codigoUsuario);
	}
	
	@PutMapping("/generarHash/{id_anuencia}")
	public AnuenciaDto generarHashAnuencia(@PathVariable("id_anuencia") long id_anuencia,
			@RequestBody AnuenciaDto anuenciaDto) {
		return anuenciaServiceImpl.generarHashAnuencia(id_anuencia, anuenciaDto);
	}
		
	@PutMapping("/autorizar/{id_anuencia}")
	public AnuenciaDto autorizarAnuencia(@PathVariable("id_anuencia") long id_anuencia,
			@RequestParam("codigoUsuario") String codigoUsuario, @RequestBody AnuenciaDto anuenciaDto) {

		return anuenciaServiceImpl.autorizarAnuencia(id_anuencia, anuenciaDto, codigoUsuario);
	}

	@PutMapping("/afectarEstatus/{id_anuencia}")
	public ProcesoDto afectarEstatusAnuencia(@PathVariable("id_anuencia") long id_anuencia,
			@RequestParam("codigoUsuario") String codigoUsuario, @RequestBody ProcesoNodoDto procesoNodoDto) {

		return anuenciaServiceImpl.afectarEstatusAnuencia(id_anuencia, procesoNodoDto, codigoUsuario);
	}

	@GetMapping("/{id_anuencia}")
	public AnuenciaDto obtenerAnuencia(@PathVariable("id_anuencia") long id_anuencia) {
		return anuenciaServiceImpl.getAnuenciaById(id_anuencia);
	}
	
	
	@GetMapping("/listaAnuencia")
	public List<BandejaAnuencia> listaAnuencia() {
		return anuenciaServiceImpl.listaAnuencia();
	}
	
	
	@GetMapping()
	public List<AnuenciaDto> listAnuencia() {
		return anuenciaServiceImpl.listAnuencia();
	}

	@GetMapping("/tipoAnuencia")
	public List<TipoAnuenciaDto> listTipoAnuencia() {
		return anuenciaServiceImpl.listTipoAnuencia();
	}

	@GetMapping("/catEntidades")
	public List<CatalogoEntidadesDto> listEntidades() {
		return anuenciaServiceImpl.listEntidades();
	}

	@GetMapping("/catAreaAdmin")
	public List<CatalogoAreaAdministrativaDto> listCatAreaAdmin() {
		return anuenciaServiceImpl.listCatAreaAdmin();
	}

	@GetMapping("/proveedores")
	public List<CatProveedoresDto> listProveedores() {
		return proveedorServiceImpl.list();
	}

	@GetMapping("/cuentaEstatus")
	public Integer countByEstatus(@RequestParam("codigoEstatus") String codigoEstatus,
			@RequestParam("usuario") String usuario) {
		return anuenciaServiceImpl.countByEstatus(codigoEstatus, usuario);
	}
	
	@GetMapping("/findByEstatusSql")
	public List<BandejaAnuencia> findByEstatusSql(@RequestParam("codigoEstatus") String codigoEstatus,
			@RequestParam("codigoEntidad") String codigoEntidad,
			@RequestParam("usuario") String usuario) {
		return anuenciaServiceImpl.findByEstatusSql(codigoEstatus, codigoEntidad, usuario);
	}

	@GetMapping("/findByEstatus")
	public List<AnuenciaDto> findByEstatus(@RequestParam("codigoEstatus") String codigoEstatus,
			@RequestParam("codigoEntidad") String codigoEntidad,
			@RequestParam("usuario") String usuario) {
		return anuenciaServiceImpl.findByEstatus(codigoEstatus, codigoEntidad, usuario);
	}

	@GetMapping("/findByEntidadSql")
	public List<BandejaAnuencia> findByEntidadSql(@RequestParam("id_entidad") Long id_entidad, 
										   @RequestParam("usuario") String usuario ) {
		return anuenciaServiceImpl.findByEntidadSql(id_entidad, usuario);
	}
	
	@GetMapping("/findByEntidad")
	public List<AnuenciaDto> findByEntidad(@RequestParam("id_entidad") Long id_entidad, 
										   @RequestParam("usuario") String usuario ) {
		return anuenciaServiceImpl.findByEntidad(id_entidad, usuario);
	}

	@PutMapping("/clone/{id_anuencia}")
	public AnuenciaDto cloneVistoBuenoToDictamenTecnico(@PathVariable("id_anuencia") long idAnuencia,
			@RequestBody ProcesoDto proceso) {

		return anuenciaServiceImpl.cloneVistoBuenoToDictamenTecnico(idAnuencia, proceso.getId());
	}

	
	@GetMapping("/searchSql")
	public List<BandejaAnuencia> searchSql(@RequestParam(required = false, name = "fechaInicio") String fechaInicio,
			@RequestParam(required = false, name = "fechaFin") String fechaFin,
			@RequestParam(required = false, name = "numero") Long numero,
			@RequestParam(required = false, name = "folio") String folio,
			@RequestParam(required = false, name = "estatus") Long idEstatus,
			@RequestParam(required = false, name = "tipo") Long idTipo,
			@RequestParam(required = false, name = "entidad") Long idEntidad,
			@RequestParam(required = false, name = "usuarioSolicitante") Long idusuarioSolicitante,
			@RequestParam(required = false, name = "unidadAdministrativa") Long idunidadAdministrativa,
			@RequestParam(required = false, name = "descripcion") String descripcion,
			@RequestParam(required = false, name = "justificacion") String justificacion,
			@RequestParam(required = false, name = "montoInicial") BigDecimal montoInicial,
			@RequestParam(required = false, name = "montoFinal") BigDecimal montoFinal,
			@RequestParam(required = false, name = "isSolicitante") Boolean isSolicitante,
			@RequestParam(required = false, name = "fechaAutorizacionInicio") String fechaAutorizacionInicio,
			@RequestParam(required = false, name = "fechaAutorizacionFin") String fechaAutorizacionFin) {
													
		return anuenciaServiceImpl.searchSql(fechaInicio, fechaFin, numero, folio, idEstatus, idTipo, idEntidad,
				idusuarioSolicitante, idunidadAdministrativa, descripcion, justificacion, montoInicial, montoFinal,
				isSolicitante, fechaAutorizacionInicio, fechaAutorizacionFin);
	}
	
	
	@GetMapping("/search")
	public List<AnuenciaDto> search(@RequestParam(required = false, name = "fechaInicio") Date fechaInicio,
			@RequestParam(required = false, name = "fechaFin") Date fechaFin,
			@RequestParam(required = false, name = "numero") Long numero,
			@RequestParam(required = false, name = "folio") String folio,
			@RequestParam(required = false, name = "estatus") Long idEstatus,
			@RequestParam(required = false, name = "tipo") Long idTipo,
			@RequestParam(required = false, name = "entidad") Long idEntidad,
			@RequestParam(required = false, name = "usuarioSolicitante") Long idusuarioSolicitante,
			@RequestParam(required = false, name = "unidadAdministrativa") Long idunidadAdministrativa,
			@RequestParam(required = false, name = "descripcion") String descripcion,
			@RequestParam(required = false, name = "justificacion") String justificacion,
			@RequestParam(required = false, name = "montoInicial") BigDecimal montoInicial,
			@RequestParam(required = false, name = "montoFinal") BigDecimal montoFinal,
			@RequestParam(required = false, name = "isSolicitante") Boolean isSolicitante) {

		Date fechaStart = fechaInicio != null ? fechaInicio : null;
		Date fechaEnd = fechaFin != null ? fechaFin : null;

		return anuenciaServiceImpl.search(fechaStart, fechaEnd, numero, folio, idEstatus, idTipo, idEntidad,
				idusuarioSolicitante, idunidadAdministrativa, descripcion, justificacion, montoInicial, montoFinal,
				isSolicitante);
	}

	@GetMapping("/estatusAnuencia")
	public List<EstatusAnuenciaDto> listEstatusAnuencia() {
		return anuenciaServiceImpl.listEstatusAnuencia();
	}

	@PutMapping("/cancelar/{id_anuencia}")
	public AnuenciaDto cancelarAnuencia(@PathVariable("id_anuencia") long id_anuencia) {

		return anuenciaServiceImpl.cancelarAnuencia(id_anuencia);
	}

	@GetMapping("/catAreaAdminByEntidad/{idEntidad}")
	public List<CatalogoAreaAdministrativaDto> listCatAreaAdmin(@PathVariable("idEntidad") long idEntidad) {
		return anuenciaServiceImpl.listCatAreaAdminPorEntidad(idEntidad);
	}

	@PutMapping("/finalizar/{id_anuencia}")
	public AnuenciaDto finalizarAnuencia(@PathVariable("id_anuencia") long id_anuencia,
			@RequestBody AnuenciaDto anuenciaDto) throws UnknownHostException {

		return anuenciaServiceImpl.finalizarAnuencia(id_anuencia, anuenciaDto);
	}
	
	@GetMapping("/obtener-anuencia-solicitante-sql")
	public List<BandejaAnuencia> listCatAreaAdminSql(@RequestParam(required = true, name = "usuario") String usuario) {
		return anuenciaServiceImpl.listaFiltroAnuenciaUsuarioSql(usuario);
	}

	@GetMapping("/obtener-anuencia-solicitante")
	public List<AnuenciaDto> listCatAreaAdmin(@RequestParam(required = true, name = "usuario") String usuario) {
		return anuenciaServiceImpl.listaFiltroAnuenciaUsuario(usuario);
	}

	@PutMapping("/desvalidar/{id_anuencia}")
	public AnuenciaDto desValidarAnuencia(@PathVariable("id_anuencia") long id_anuencia,
			@RequestBody AnuenciaDto anuenciaDto) throws UnknownHostException {

		return anuenciaServiceImpl.desValidarAnuencia(id_anuencia, anuenciaDto);
	}
	
	@GetMapping("/findByConsulta")
	public AnuenciaDto findByConsulta(
			@RequestParam(required = false, name = "numeroAnuencia") Long numeroAnuencia,
			@RequestParam(required = false, name = "numeroRequisicion") String numeroRequisicion) {


		return anuenciaServiceImpl.consultarAnuencia(numeroAnuencia, numeroRequisicion);
	}
	
	@PutMapping("/firmaHashMasivo/{id_anuencia}")
	public AnuenciaDto firmaHashMasivo(@PathVariable("id_anuencia") long id_anuencia,
			@RequestBody FirmaHash firmasHash, @RequestParam String tipoFirma)throws UnknownHostException {		
		return anuenciaServiceImpl.firmaHashMasivo(id_anuencia, firmasHash, tipoFirma);
	}
}
