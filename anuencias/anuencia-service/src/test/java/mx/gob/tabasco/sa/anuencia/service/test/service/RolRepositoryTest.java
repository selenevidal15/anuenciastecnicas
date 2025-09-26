package mx.gob.tabasco.sa.anuencia.service.test.service;

import static org.junit.Assert.assertNotNull;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.PermisoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.RolDetalleDto;
import mx.gob.tabasco.sa.anuencia.data.dto.RolDto;
import mx.gob.tabasco.sa.anuencia.data.model.Accion;
import mx.gob.tabasco.sa.anuencia.data.model.Modulo;
import mx.gob.tabasco.sa.anuencia.data.repository.AccionRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.ModuloRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PermisoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.RolRepository;
import mx.gob.tabasco.sa.anuencia.service.impl.RolServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.test.repository.JpaConfigurationTest;


@Transactional
@RunWith(SpringRunner.class)
@ContextConfiguration(classes= {JpaConfigurationTest.class,RolServiceImpl.class})
public class RolRepositoryTest {
	
	@Autowired
	RolServiceImpl impl = new RolServiceImpl();
	
	@Autowired
	RolRepository rolRepository;
	
	@Autowired
	AccionRepository accionRepository;
	
	@Autowired
	ModuloRepository moduloRepository;
	
	@Autowired
	PermisoRepository permisoRepository;
	
	
	@Test
	public void guardarRol() {
		Accion accion = new Accion();
		accion.setCodigo("ACCESAR");
		
		Accion accionConsulta = accionRepository.findAll().get(0);
		Modulo moduloConsulta = moduloRepository.findAll().get(0);
		
		RolDto rolDto = new RolDto();
		rolDto.setCodigo("ROL_PRUEBA");
		rolDto.setDescripcion("Rol de prueba");
		rolDto.setFormatosalida("ROL_PRUEBA");
		
		List<PermisoDto> listaPermiso = new ArrayList<PermisoDto>();
		
		PermisoDto permisoDto = new PermisoDto();
		permisoDto.setIdAccion(accionConsulta.getId());
		permisoDto.setIdModulo(moduloConsulta.getId());
		
		listaPermiso.add(permisoDto);
		
		RolDetalleDto rolDetalle = new RolDetalleDto();
		rolDetalle.setRolDto(rolDto);
		rolDetalle.setListaPermisos(listaPermiso);
		RolDto rolDtoResult = impl.guardarRol(rolDetalle);
		assertNotNull("El registro no se genero.",rolDtoResult.getId());
	}

	@Test
	public void obtenerRol() {
		Accion accion = new Accion();
		accion.setCodigo("ACCESAR");
		
		Accion accionConsulta = accionRepository.findAll().get(0);
		Modulo moduloConsulta = moduloRepository.findAll().get(0);
		
		RolDto rolDto = new RolDto();
		rolDto.setCodigo("ROL_PRUEBA");
		rolDto.setDescripcion("Rol de prueba");
		rolDto.setFormatosalida("ROL_PRUEBA");
		
		List<PermisoDto> listaPermiso = new ArrayList<PermisoDto>();
		
		PermisoDto permisoDto = new PermisoDto();
		permisoDto.setIdAccion(accionConsulta.getId());
		permisoDto.setIdModulo(moduloConsulta.getId());
		
		listaPermiso.add(permisoDto);
		
		RolDetalleDto rolDetalle = new RolDetalleDto();
		rolDetalle.setRolDto(rolDto);
		rolDetalle.setListaPermisos(listaPermiso);
		RolDto rolDtoResult = impl.guardarRol(rolDetalle);
		assertNotNull("El registro no se genero.",rolDtoResult.getId());
		
		RolDto rolConsultaGet = impl.getRol(rolDtoResult.getId());
		
		assertNotNull("El registro no se encontro.",rolConsultaGet);
	}
	
	@Test
	public void obtenerListRoles() {
		List<RolDto>rolConsultaGet = impl.obtenerRoles();
		assertNotNull("No se encontraron registros.",rolConsultaGet);	
	}
	
	@Test
	public void obtenerCambiarEstatus() {
		Accion accion = new Accion();
		accion.setCodigo("ACCESAR");
		
		Accion accionConsulta = accionRepository.findAll().get(0);
		Modulo moduloConsulta = moduloRepository.findAll().get(0);
		
		RolDto rolDto = new RolDto();
		rolDto.setCodigo("ROL_PRUEBA");
		rolDto.setDescripcion("Rol de prueba");
		rolDto.setFormatosalida("ROL_PRUEBA");
		
		List<PermisoDto> listaPermiso = new ArrayList<PermisoDto>();
		
		PermisoDto permisoDto = new PermisoDto();
		permisoDto.setIdAccion(accionConsulta.getId());
		permisoDto.setIdModulo(moduloConsulta.getId());
		
		listaPermiso.add(permisoDto);
		
		RolDetalleDto rolDetalle = new RolDetalleDto();
		rolDetalle.setRolDto(rolDto);
		rolDetalle.setListaPermisos(listaPermiso);
		RolDto rolDtoResult = impl.guardarRol(rolDetalle);
		
		assertNotNull("El registro no se genero.",rolDtoResult.getId());
		
		RolDto rolConsultaGet = impl.getRol(rolDtoResult.getId());
		
		assertNotNull("El registro no se encontro.",rolConsultaGet);
		
		RolDto rolConsultaUpdate = impl.getRol(rolDtoResult.getId());
		
		rolConsultaUpdate.setActivo(Boolean.FALSE);
		
		RolDto objUpdate = impl.activaDesactivaRol(rolConsultaGet.getId(), rolConsultaUpdate.getActivo());
		
		assertNotNull("El cambio de estado no se realizo correctamente.",objUpdate);
	}
}
