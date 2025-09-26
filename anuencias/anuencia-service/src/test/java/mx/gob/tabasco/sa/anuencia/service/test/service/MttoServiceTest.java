package mx.gob.tabasco.sa.anuencia.service.test.service;

import static org.junit.Assert.assertNotNull;

import java.util.Map;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.service.impl.MttoServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.test.repository.JpaConfigurationTest;

@Transactional
@RunWith(SpringRunner.class)
@ContextConfiguration(classes = {JpaConfigurationTest.class, MttoServiceImpl.class })
public class MttoServiceTest {
	
	@Autowired
	MttoServiceImpl impl = new MttoServiceImpl();
	
	@Test
	public void getSystemPropertiesTest() {
		Map<String, String> properties = impl.getSystemProperties();
		assertNotNull("No se encontraron propiedades.", properties);
	}

}
