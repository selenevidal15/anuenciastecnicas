package mx.gob.tabasco.sa.anuencia.service.test.service;

import static org.junit.Assert.assertNotNull;

import java.util.List;
import java.util.Optional;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentoDto;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaObservacionRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.AnuenciaObservacionMapperImpl;
import mx.gob.tabasco.sa.anuencia.mapper.impl.TablaColumnaMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.impl.AnuenciaDocumentoServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.impl.AnuenciaServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.test.repository.JpaConfigurationTest;

@Transactional
@RunWith(SpringRunner.class)
@ContextConfiguration(classes = { JpaConfigurationTest.class, AnuenciaDocumentoServiceImpl.class, AnuenciaServiceImpl.class,
		AnuenciaObservacionMapperImpl.class, TablaColumnaMapperImpl.class, AnuenciaObservacionRepository.class })
public class AnuenciaDocumentoRespositoryTest {
	
	@Autowired
	AnuenciaDocumentoServiceImpl observacionServiceImpl = new AnuenciaDocumentoServiceImpl();

	@Autowired
	AnuenciaRepository anuenciaRepository;
	
	
	@Test
	public void getAnuenciasDocumentos() {
		Anuencia anuencia = new Anuencia();
		anuencia.setDescripcion("Anuencia para observacion");
		
		Optional<Anuencia> anuenciaConsulta = anuenciaRepository.findOne(Example.of(anuencia));
		
		 List<AnuenciaDocumentoDto> anuenciaList = this.observacionServiceImpl.getAnuenciasDocumentos(anuenciaConsulta.get().getId());
		
		 assertNotNull("No se obtuvo documentos", anuenciaList);
	}
	
}
