package mx.gob.tabasco.sa.anuencia.service.test.service;

import static mx.gob.tabasco.sa.anuencia.data.model.Anuencia.ENTIDAD_ANUENCIA;
import static mx.gob.tabasco.sa.anuencia.data.model.EstatusObservacion.REGISTRADA;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaObservacionPaqueteDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoAreaAdministrativaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoEntidadesDto;
import mx.gob.tabasco.sa.anuencia.data.dto.EstatusAnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ProcesoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.TipoAnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.model.Tabla;
import mx.gob.tabasco.sa.anuencia.data.model.TablaColumna;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaObservacionPaqueteRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaObservacionRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.TablaColumnaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.TablaRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.AnuenciaObservacionMapperImpl;
import mx.gob.tabasco.sa.anuencia.mapper.impl.TablaColumnaMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.impl.AnuenciaServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.impl.ObservacionServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.impl.ProcesoServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.test.repository.JpaConfigurationTest;

@Transactional
@RunWith(SpringRunner.class)
@ContextConfiguration(classes = { JpaConfigurationTest.class, ObservacionServiceImpl.class, AnuenciaServiceImpl.class,
		AnuenciaObservacionMapperImpl.class, TablaColumnaMapperImpl.class, AnuenciaObservacionRepository.class,
		ProcesoServiceImpl.class })
public class ObservacionRepositoryTest {

	@Autowired
	ObservacionServiceImpl observacionServiceImpl = new ObservacionServiceImpl();

	@Autowired
	ProcesoServiceImpl procesoServiceImpl = new ProcesoServiceImpl();

	@Autowired
	TablaColumnaRepository tablaColumnaRepository;

	@Autowired
	TablaRepository tablaRepository;

	@Autowired
	AnuenciaObservacionPaqueteRepository paqueteRepository;

	@Autowired
	AnuenciaServiceImpl impl = new AnuenciaServiceImpl();

	@Test
	// @Rollback(false)
	public void guardarTest() throws Exception {
		AnuenciaDto anuenciaDto = this.getAnuenciaDto();
		AnuenciaDto anuenciaDtoSave = impl.guardarAnuencia(anuenciaDto);

		ObservacionDto observacionDto = this.getObservacionDto();
		observacionDto.getAnuenciaObservacion().setIdAnuencia(anuenciaDtoSave.getId());
		observacionDto.getObservacionPaquete().setIdAnuencia(anuenciaDtoSave.getId());

		AnuenciaObservacionDto AnuenciaObservacionDtoSave = observacionServiceImpl
				.guardarAnuenciaObservacion(observacionDto);

		assertNotNull(AnuenciaObservacionDtoSave.getId());
	}

	@Test
	// @Rollback(false)
	public void actualizarTest() throws Exception {
		AnuenciaDto anuenciaDto = this.getAnuenciaDto();
		AnuenciaDto anuenciaDtoSave = impl.guardarAnuencia(anuenciaDto);

		ObservacionDto observacionDto = this.getObservacionDto();
		observacionDto.getAnuenciaObservacion().setIdAnuencia(anuenciaDtoSave.getId());
		observacionDto.getObservacionPaquete().setIdAnuencia(anuenciaDtoSave.getId());

		AnuenciaObservacionDto anuenciaObservacionDtoSave = observacionServiceImpl
				.guardarAnuenciaObservacion(observacionDto);

		anuenciaObservacionDtoSave.setDatoFinal("solucionado");
		anuenciaObservacionDtoSave.setModulo(ENTIDAD_ANUENCIA);

		AnuenciaObservacionDto AnuenciaObservacionDtoUpadate = observacionServiceImpl
				.actualizarAnuenciaObservacion(anuenciaObservacionDtoSave, anuenciaObservacionDtoSave.getId());

		assertEquals(AnuenciaObservacionDtoUpadate.getDatoFinal(), anuenciaObservacionDtoSave.getDatoFinal());
	}

	@Test
	// @Rollback(false)
	public void eliminarAnuenciaObservacionTest() throws Exception {

		AnuenciaDto anuenciaDto = this.getAnuenciaDto();
		AnuenciaDto anuenciaDtoSave = impl.guardarAnuencia(anuenciaDto);

		ObservacionDto observacionDto = this.getObservacionDto();
		observacionDto.getAnuenciaObservacion().setIdAnuencia(anuenciaDtoSave.getId());
		observacionDto.getObservacionPaquete().setIdAnuencia(anuenciaDtoSave.getId());

		AnuenciaObservacionDto anuenciaObservacionDtoSave = observacionServiceImpl
				.guardarAnuenciaObservacion(observacionDto);

		assertNotNull(anuenciaObservacionDtoSave.getId());

		AnuenciaObservacionDto anuenciaObservacionDtoDelete = observacionServiceImpl.eliminarAnuenciaObservacion(
				anuenciaObservacionDtoSave.getIdPaqueteObservacion(), anuenciaObservacionDtoSave.getId());

		assertNotNull(anuenciaObservacionDtoDelete);

	}

	@Test
	// @Rollback(false)
	public void obtenerConfiguracionColumnaTest() throws Exception {
		Optional<Tabla> tabla = tablaRepository.findByCodigo("ANUENCIA");

		List<TablaColumna> tablaColumna = tablaColumnaRepository.findByTabla(tabla.get());

		AnuenciaDto anuenciaDto = this.getAnuenciaDto();
		AnuenciaDto anuenciaDtoSave = impl.guardarAnuencia(anuenciaDto);

		ObservacionDto observacionDto = this.getObservacionDto();
		observacionDto.getAnuenciaObservacion().setIdAnuencia(anuenciaDtoSave.getId());
		observacionDto.getObservacionPaquete().setIdAnuencia(anuenciaDtoSave.getId());

		AnuenciaObservacionDto anuenciaObservacionDtoSave = observacionServiceImpl
				.guardarAnuenciaObservacion(observacionDto);

		assertNotNull(anuenciaObservacionDtoSave);

		ObservacionDto observacioDto = observacionServiceImpl.getColumnObservar(ENTIDAD_ANUENCIA,
				tablaColumna.get(1).getColumna(), anuenciaDtoSave.getId());

		assertNotNull(observacioDto);
	}

	private AnuenciaDto getAnuenciaDto() {
		ProcesoDto procesoDto = new ProcesoDto();
		procesoDto.setCodigoUsuario("sistema");
		procesoDto.setCodigoFlujo("FLUJO_ANUENCIA_2019");

		ProcesoDto procesoDtoResult = procesoServiceImpl.crear(procesoDto);

		EstatusAnuenciaDto estatusAnuenciaDto = new EstatusAnuenciaDto();
		estatusAnuenciaDto.setId(Long.valueOf(1));

		TipoAnuenciaDto tipoAnuenciaDto = new TipoAnuenciaDto();
		tipoAnuenciaDto.setId(Long.valueOf(1));

		CatalogoEntidadesDto catalogoEntidadesDto = new CatalogoEntidadesDto();
		catalogoEntidadesDto.setId(Long.valueOf(1));

		CatalogoAreaAdministrativaDto catalogoAreaAdministrativaDto = new CatalogoAreaAdministrativaDto();
		catalogoAreaAdministrativaDto.setId(Long.valueOf(1));

		AnuenciaDto anuenciaDto = new AnuenciaDto();
		anuenciaDto.setDescripcion("Primer anuencia de tipo Test");
		anuenciaDto.setJustificacion("Prueba unitaria para ver si el servicio es correcto.");
		anuenciaDto.setFechaSolicitud(new Date());
		anuenciaDto.setNumeroSolicitud("1");
		anuenciaDto.setFolioInternoSolicitud("Anuecia-Test-001");
		anuenciaDto.setProceso(procesoDtoResult);
		anuenciaDto.setEstatusAnuenciaDto(estatusAnuenciaDto);
		anuenciaDto.setTipoAnuenciaDto(tipoAnuenciaDto);
		anuenciaDto.setCatalogoEntidadesDto(catalogoEntidadesDto);
		anuenciaDto.setCatalogoAreaAdministrativaDto(catalogoAreaAdministrativaDto);
		anuenciaDto.setUsuarioEnlace("captura");
		anuenciaDto.setUsuarioSolicitante("captura");
		anuenciaDto.setUsuarioAutorizaAnuencia("sistema");
		anuenciaDto.setUsusarioValidaAnuencia("sistema");
		// Atributos de complemento
		anuenciaDto.setFechaRecepcionOfiSolicitud(new Date());
		anuenciaDto.setFechaOficioSolicitud(new Date());
		anuenciaDto.setNumeroOficioSolicitud("123");
		anuenciaDto.setNumeroRequisicion("1234");
		anuenciaDto.setNumeroAutorizacionAnuencia("12345");
		anuenciaDto.setFechaAutorizacionAnuencia(new Date());
		anuenciaDto.setNumeroOficioRespuestaAnuencia("123456");
		anuenciaDto.setFechaOficioRespuestaAnuencia(new Date());
		anuenciaDto.setFechaEntregaOficioRespuestaAnuencia(new Date());
		anuenciaDto.setNumeroEnviosRevision("1");
		anuenciaDto.setDescripcionPuestoSoli("Test-complemento-Anuencia");
		anuenciaDto.setNumeroTelSolicitante("932116953");
		anuenciaDto.setNumeroExtensionTelSolicitante("993");
		anuenciaDto.setNumeroCelularSolicitante("9963256");
		anuenciaDto.setCorreoSolicitante("correoprueba@gmail.com");
		anuenciaDto.setDescripcionPuestoEnlace("enlace-prueba-test");
		anuenciaDto.setNumeroExtensionTelEnlace("9963256");
		anuenciaDto.setNumeroCelularEnlace("995632596");
		anuenciaDto.setCorreoEnlace("correo@gmail.com");
		anuenciaDto.setCumpleDocumentos(true);
		anuenciaDto.setCumpleLineamientos(true);
		anuenciaDto.setCumplePrecioMercado(true);
		anuenciaDto.setCumpleFactibilidad(true);
		return anuenciaDto;
	}

	private ObservacionDto getObservacionDto() {
		Optional<Tabla> tabla = tablaRepository.findByCodigo("ANUENCIA");

		List<TablaColumna> tablaColumna = tablaColumnaRepository.findByTabla(tabla.get());

		AnuenciaObservacionDto anuenciaObservacionDto = new AnuenciaObservacionDto();
		// anuenciaObservacionDto.setIdAnuencia(anuenciaDtoSave.getId());
		anuenciaObservacionDto.setDatoInicial("La anuencia esta mal estructurada.");
		anuenciaObservacionDto.setObservacion("La anuencia requiere corregir la observacion");
		anuenciaObservacionDto.setUsuarioRegistro("sistema");
		anuenciaObservacionDto.setIdTablaColumna(tablaColumna.get(1).getId());
		anuenciaObservacionDto.setModulo(ENTIDAD_ANUENCIA);

		ObservacionDto observacionDto = new ObservacionDto();

		AnuenciaObservacionPaqueteDto paqueteDto = new AnuenciaObservacionPaqueteDto();
		paqueteDto.setEstatusPaquete(REGISTRADA);
		// paqueteDto.setIdAnuencia(anuenciaDtoSave.getId());
		paqueteDto.setUsuarioRegistro("sistema");

		observacionDto.setObservacionPaquete(paqueteDto);
		observacionDto.setAnuenciaObservacion(anuenciaObservacionDto);

		return observacionDto;
	}

}
