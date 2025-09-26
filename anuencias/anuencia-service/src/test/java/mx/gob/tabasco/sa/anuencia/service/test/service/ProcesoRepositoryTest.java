package mx.gob.tabasco.sa.anuencia.service.test.service;

import static org.junit.Assert.assertNotNull;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.NodoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ProcesoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ProcesoNodoDto;
import mx.gob.tabasco.sa.anuencia.service.impl.ProcesoServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.test.repository.JpaConfigurationTest;

@Transactional
@RunWith(SpringRunner.class)
@ContextConfiguration(classes = { JpaConfigurationTest.class, ProcesoServiceImpl.class })
public class ProcesoRepositoryTest {

	@Autowired
	ProcesoServiceImpl procesoServiceImpl = new ProcesoServiceImpl();

	@Test
	@Rollback(false)
	public void crearTest() {
		ProcesoDto procesoDto = new ProcesoDto();
		procesoDto.setCodigoUsuario("sistema");
		procesoDto.setCodigoFlujo("FLUJO_ANUECIA_2019");

		ProcesoDto procesoDtoResult = procesoServiceImpl.crear(procesoDto);
		assertNotNull(procesoDtoResult);
	}

	@Test
	@Rollback(false)
	public void realizarActividadTest() {
		ProcesoNodoDto procesoNodoDto = new ProcesoNodoDto();
		procesoNodoDto.setId(49L);

		NodoDto nodoDto = new NodoDto();

		nodoDto.setCodigo("ACTIVIDAD");

		String codigoUsuario = "sistema";
		
		procesoNodoDto.setNodoDto(nodoDto);

		ProcesoDto procesoDtoResult = procesoServiceImpl.realizarActividad(procesoNodoDto, codigoUsuario);
		assertNotNull(procesoDtoResult);
	}

	@Test
	@Rollback(false)
	public void validarCompuertaExclusivaTest() {
		ProcesoNodoDto procesoNodoDto = new ProcesoNodoDto();
		procesoNodoDto.setId(47L);

		String codigoEstado = "RECHAZADA";
		String codigoUsuario = "sistema";

		ProcesoDto procesoDtoResult = procesoServiceImpl.validarCompuertaExclusiva(procesoNodoDto, codigoEstado, codigoUsuario);
		assertNotNull(procesoDtoResult);
	}
	
	@Test
	@Rollback(false)
	public void validarCompuertaEventoTest() {
		ProcesoNodoDto compuerta = new ProcesoNodoDto();
		compuerta.setId(47L);

		String codigoEvento = "CALIFICAR_VALIDADOR";
		String codigoUsuario = "sistema";

		ProcesoDto procesoDtoResult = procesoServiceImpl.validarCompuertaBasadaEvento(compuerta, codigoEvento, codigoUsuario);
		assertNotNull(procesoDtoResult);
	}
}
