package mx.gob.tabasco.sa.anuencia.service.test.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import java.net.UnknownHostException;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoAreaAdministrativaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoEntidadesDto;
import mx.gob.tabasco.sa.anuencia.data.dto.EstatusAnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ProcesoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.TipoAnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaRepository;
import mx.gob.tabasco.sa.anuencia.service.impl.AnuenciaServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.impl.ProcesoServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.test.repository.JpaConfigurationTest;

/**
 * 
 * @author Efra�n Gonz�lez Ru�z
 *
 */
@Transactional
@RunWith(SpringRunner.class)
@ContextConfiguration(classes= {JpaConfigurationTest.class, AnuenciaServiceImpl.class, ProcesoServiceImpl.class})
public class AnuenciaRepositoryTest {
	
	@Autowired
	AnuenciaServiceImpl impl = new AnuenciaServiceImpl();
	
	@Autowired
	ProcesoServiceImpl procesoServiceImpl = new ProcesoServiceImpl();
	
	@Autowired
	AnuenciaRepository anuenciaRepository;
	
	@Test
	@Rollback(false)
	public void guardarAnuencia() throws SQLException {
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
		//Atributos de complemento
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
		
		AnuenciaDto anuenciaDtoSave = impl.guardarAnuencia(anuenciaDto);
		
		assertNotNull("No se guardo la anuencia", anuenciaDtoSave);
		
	}
	
	@Test
	@Rollback(true)
	public void ActualizarAnuencia() throws SQLException, UnknownHostException {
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
		anuenciaDto.setDescripcion("Primer anuencia de tipo Test-update");
		anuenciaDto.setJustificacion("Prueba unitaria para ver si el servicio es correcto-update.");
		anuenciaDto.setFechaSolicitud(new Date());
		anuenciaDto.setNumeroSolicitud("1");
		anuenciaDto.setFolioInternoSolicitud("Anuecia-Test-001-update");
		anuenciaDto.setProceso(procesoDtoResult);
		anuenciaDto.setEstatusAnuenciaDto(estatusAnuenciaDto);
		anuenciaDto.setTipoAnuenciaDto(tipoAnuenciaDto);
		anuenciaDto.setCatalogoEntidadesDto(catalogoEntidadesDto);
		anuenciaDto.setCatalogoAreaAdministrativaDto(catalogoAreaAdministrativaDto);
		anuenciaDto.setUsuarioEnlace("captura");
		anuenciaDto.setUsuarioSolicitante("captura");
		anuenciaDto.setUsuarioAutorizaAnuencia("sistema");
		anuenciaDto.setUsusarioValidaAnuencia("sistema");
		//Atributos de complemento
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
		anuenciaDto.setDescripcionPuestoSoli("Test-complemento-Anuencia-update");
		anuenciaDto.setNumeroTelSolicitante("932116953");
		anuenciaDto.setNumeroExtensionTelSolicitante("993");
		anuenciaDto.setNumeroCelularSolicitante("9963256");
		anuenciaDto.setCorreoSolicitante("correoprueba@gmail.com");
		anuenciaDto.setDescripcionPuestoEnlace("enlace-prueba-test");
		anuenciaDto.setNumeroExtensionTelEnlace("2569");
		anuenciaDto.setNumeroCelularEnlace("995632596");
		anuenciaDto.setCorreoEnlace("correo@gmail.com");
		anuenciaDto.setCumpleDocumentos(true);
		anuenciaDto.setCumpleLineamientos(true);
		anuenciaDto.setCumplePrecioMercado(true);
		anuenciaDto.setCumpleFactibilidad(true);

		AnuenciaDto anuenciaDtoSave = impl.guardarAnuencia(anuenciaDto);
		
		anuenciaDtoSave.setJustificacion("Update test Anuencia");
		
		AnuenciaDto anuenciaDtoUpdate = impl.actualizarAnuencia(anuenciaDtoSave.getId(), anuenciaDtoSave);
		
		assertEquals("M�todo de actualizacion incorrecto",anuenciaDtoUpdate.getJustificacion(), "Update test Anuencia");
	}
	
	@Test
	public void listAnuencia() {
		List<AnuenciaDto> anuenciaDtos = impl.listAnuencia();

		assertNotNull("La consulta no devolvi� registros.", anuenciaDtos);
	}
	
	
	

}
