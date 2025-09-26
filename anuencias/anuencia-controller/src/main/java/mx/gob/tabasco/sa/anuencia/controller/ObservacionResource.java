package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaLoteSolventaObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaObservacionPaqueteDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaObservacionSolventaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.dto.PaqueteModuloObservacionDto;
import mx.gob.tabasco.sa.anuencia.service.impl.ObservacionServiceImpl;


@RestController
@RequestMapping("/api/observacion")
public class ObservacionResource {
	@Autowired
	ObservacionServiceImpl observacionService;

	@PostMapping()
	public AnuenciaObservacionDto guardarAnuenciaObservacion(@RequestBody ObservacionDto observacionDto) throws Exception {
		return observacionService.guardarAnuenciaObservacion(observacionDto);
	}

	@PutMapping("/{id_observacion}")
	public AnuenciaObservacionDto actualizarAnuenciaObservacion(
			@PathVariable("id_observacion") long id_observacion,
			@RequestBody AnuenciaObservacionDto anuenciaObservacionDto) throws Exception {
		
		return observacionService.actualizarAnuenciaObservacion(anuenciaObservacionDto,id_observacion);
	}

	@PutMapping("/actualizar-masivo-observaciones/{id_paquete}")
	public List<AnuenciaObservacionDto> actualizarObservacionMasivo(
			@PathVariable("id_paquete") long id_paquete,
			@RequestParam(required = false, name = "usuario") String usuarioSesion,
			@RequestParam(required = false, name = "estatus") String estatusApruebaRechaza,
			@RequestBody List<AnuenciaObservacionDto> listaAnuenciaObservacionDto) throws Exception {
		
		return observacionService.actualizarObservacionesMasivo(listaAnuenciaObservacionDto, usuarioSesion, id_paquete,estatusApruebaRechaza);
	}
	
	@PutMapping("/paquete/{id_paquete}")
	public AnuenciaObservacionPaqueteDto actualizarPaqueteObservacion(
			@RequestBody AnuenciaObservacionPaqueteDto paquete ,
			@PathVariable("id_paquete") long id_paquete,
			@RequestParam(required = false, name = "usuario") String usuario) throws Exception {

		return observacionService.actualizarPaqueteObservacion(paquete, id_paquete,usuario);
	}
	
	@DeleteMapping("/{id_paquete}/{id_anuencia_observacion}")
	public AnuenciaObservacionDto actualizarAnuenciaObservacion(
			@PathVariable("id_paquete") long id_paquete,
			@PathVariable("id_anuencia_observacion") long id_anuencia_observacion) throws Exception {

		return observacionService.eliminarAnuenciaObservacion(id_paquete,id_anuencia_observacion);
	}

	/**
	 * Obtiene la configuracion de la columna a observar
	 * @param codigo_modulo_observacion
	 * @param idEntidadGenerica
	 * @param columna_des
	 * @return
	 * @throws Exception
	 */
	@GetMapping()
	public ObservacionDto getColumnObservar(
			@RequestParam(required = false, name = "codigo_modulo_observacion") String codigo_modulo_observacion,
			@RequestParam(required = false, name = "id_entidad_generica") Long idEntidadGenerica,
			@RequestParam(required = false, name = "columna_desc") String columna_des) throws Exception {

		return observacionService.getColumnObservar(codigo_modulo_observacion, columna_des, idEntidadGenerica);
	}
	
	/**
	 * Metodo que obtiene columnas un resumen de las columnas observadas por modulo.
	 * @param codigo_modulo_observacion
	 * @param idEntidadGenerica
	 * @return
	 * @throws Exception
	 */
	@GetMapping("/listar")
	public List<ObservacionDto> obtenerColumnasTablasObservar(
			@RequestParam(required = false, name = "codigo_modulo_observacion") String codigo_modulo_observacion,
			@RequestParam(required = false, name = "id_entidad_generica") Long idEntidadGenerica) throws Exception {

		return observacionService.obtenerColumnasTablasObservar(codigo_modulo_observacion, idEntidadGenerica,null);
	}
	
	/**
	 * Detalle de paquetes de observaciones realizadas a una anuencia.
	 * @param idEntidadGenerica
	 * @return lista de paquete detallados.
	 * @throws Exception
	 */
	@GetMapping("/obtener-paquete-detalle/{id_anuencia}")
	public List<PaqueteModuloObservacionDto> getPaqueteObservacionDetalle(
			@PathVariable("id_anuencia") long id_anuencia) throws Exception {

		return observacionService.getPaqueteObservacionDetalle(id_anuencia);
	}
	
	@GetMapping("/obtener-observaciones-solventa/{id_anuencia}")
	public List<AnuenciaObservacionDto> getObservacioneSolventar(
			@PathVariable("id_anuencia") long id_anuencia) throws Exception {

 		return observacionService.getObservacionesGenerales(id_anuencia);
	}
	
	/**
	 * Metodo para solventar una anuencia.
	 * @param solventa
	 * @return AnuenciaObservacionSolventaDto
	 * @throws Exception
	 */
	@PutMapping("/solventa-anuencia")
	public AnuenciaObservacionSolventaDto updateAnuenciaSolventa(
			@RequestBody AnuenciaObservacionSolventaDto solventa,	
			@RequestParam(required = false, name = "usuario") String usuarioSesion) throws Exception {

		return observacionService.updateAnuenciaSolventa(solventa,usuarioSesion);
	}
	
	/**
	 * Metodo para solventar anuencia lote
	 * @param solventa
	 * @return AnuenciaLoteSolventaObservacionDto
	 * @throws Exception
	 */
	@PutMapping("/solventa-anuencia-lote")
	public AnuenciaLoteSolventaObservacionDto updateAnuenciaLoteSolventa(
			@RequestBody AnuenciaLoteSolventaObservacionDto solventa,
			@RequestParam(required = false, name = "usuario") String usuarioSesion) throws Exception {

		return observacionService.updateAnuenciaLoteSolventa(solventa,usuarioSesion);
	}
	
	@GetMapping("/estatus-observacion-verificar/{id_anuencia}")
	public Map<String, Object> validaObservacionesSinValidar(
			@PathVariable("id_anuencia") long id_anuencia) throws Exception {
		return observacionService.validaObservacionSinValidar(id_anuencia);
	}
}
