package mx.gob.tabasco.sa.anuencia.service.test.service;

import static org.junit.Assert.assertNotNull;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.FlujoDto;
import mx.gob.tabasco.sa.anuencia.service.impl.FlujoServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.test.repository.JpaConfigurationTest;

@Transactional
@RunWith(SpringRunner.class)
@ContextConfiguration(classes = { JpaConfigurationTest.class, FlujoServiceImpl.class })
public class FlujoRepositoryTest {

	@Autowired
	FlujoServiceImpl flujoServiceImpl = new FlujoServiceImpl();

	@Test
	public void getByCodigoTest() {
		String codigo = "FLUJO_ANUECIA_2019";

		FlujoDto flujoDtoResult = flujoServiceImpl.getByCodigo(codigo);

		assertNotNull(flujoDtoResult);
	}
}
