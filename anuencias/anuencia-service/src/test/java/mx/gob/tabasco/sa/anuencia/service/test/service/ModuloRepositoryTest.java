package mx.gob.tabasco.sa.anuencia.service.test.service;

import static org.junit.Assert.assertNotNull;

import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.ModuloDto;
import mx.gob.tabasco.sa.anuencia.service.impl.ModuloServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.test.repository.JpaConfigurationTest;

@Transactional
@RunWith(SpringRunner.class)
@ContextConfiguration(classes = { JpaConfigurationTest.class, ModuloServiceImpl.class })
public class ModuloRepositoryTest {
	@Autowired
	ModuloServiceImpl impl = new ModuloServiceImpl();

	@Test
	public void obtenerPermisos() {
		List<ModuloDto> listModulo = impl.obtenerModulos("ADMINISTRADOR_SISTEMA");
		assertNotNull("El registro no se genero.",listModulo);
	}
}
