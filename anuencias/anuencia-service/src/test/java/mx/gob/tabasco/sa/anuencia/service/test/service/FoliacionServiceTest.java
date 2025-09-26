package mx.gob.tabasco.sa.anuencia.service.test.service;

import static mx.gob.tabasco.sa.anuencia.data.model.Foliacion.FOLIO_ANUENCIATECNICA;
import static mx.gob.tabasco.sa.anuencia.data.model.Foliacion.FOLIO_INTERNO_DICTAMEN;
import static mx.gob.tabasco.sa.anuencia.data.model.Foliacion.FOLIO_INTERNO_VISTOBUENO;
import static mx.gob.tabasco.sa.anuencia.data.model.Foliacion.FOLIO_SOLICITUD_DICTAMEN;
import static mx.gob.tabasco.sa.anuencia.data.model.Foliacion.FOLIO_SOLICITUD_VISTOBUENO;
import static mx.gob.tabasco.sa.anuencia.data.model.Foliacion.FOLIO_VISTOBUENO;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Formatter;
import java.util.Optional;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaDictamenVistoBueno;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PlantillaDictamenVistoBuenoRepository;
import mx.gob.tabasco.sa.anuencia.service.impl.FoliacionServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.test.repository.JpaConfigurationTest;

@Transactional
@RunWith(SpringRunner.class)
@ContextConfiguration(classes = { JpaConfigurationTest.class, FoliacionServiceImpl.class })
public class FoliacionServiceTest {

	@Autowired
	FoliacionServiceImpl foliacionImpl = new FoliacionServiceImpl();

	@Autowired
	PlantillaDictamenVistoBuenoRepository plantillaRepository;

	@Autowired
	AnuenciaRepository anuenciaRepository;

	private Formatter formatter;

	@Test
	@Rollback(false)
	public void getFolio() {

		String folioInterniDcitamen = foliacionImpl.obtenerFoliacion(FOLIO_INTERNO_DICTAMEN);
		String folioInternoVistoBueno = foliacionImpl.obtenerFoliacion(FOLIO_INTERNO_VISTOBUENO);
		String folioSolicitudDictamen = foliacionImpl.obtenerFoliacion(FOLIO_SOLICITUD_DICTAMEN);
		String folioSolcitudVistoBueno = foliacionImpl.obtenerFoliacion(FOLIO_SOLICITUD_VISTOBUENO);
		String folioAnuenciaTecnica = foliacionImpl.obtenerFoliacion(FOLIO_ANUENCIATECNICA);
		String folioVistoBueno = foliacionImpl.obtenerFoliacion(FOLIO_VISTOBUENO);

		System.out.print(folioInterniDcitamen);
		System.out.print(folioInternoVistoBueno);
		System.out.print(folioSolicitudDictamen);
		System.out.print(folioSolcitudVistoBueno);
		System.out.print(folioAnuenciaTecnica);
		System.out.print(folioVistoBueno);
	}

	@Test
	public void folio() {
		formatter = new Formatter();
		
		Optional<PlantillaDictamenVistoBueno> plantilla = plantillaRepository.findByTipo("VISTOBUENO");
		Optional<Anuencia> anuencia = anuenciaRepository.findById(2200l);

		Integer consecutivo = anuenciaRepository.countFolio(anuencia.get().getCatalogoEntidade(),
				anuencia.get().getTipoAnuencia());

		
		
		String numeroOficioRespuesta = plantilla.get().getFolioOficioRespuesta()
				.replace("YY", new SimpleDateFormat("yy").format(Calendar.getInstance().getTime()))
				.replace("COD_ENT_SOL", anuencia.get().getCatalogoEntidade().getCodigo())
				.replace("CONSEC_ENT", formatter.format("%03d", consecutivo + 1).toString());

		System.out.print(numeroOficioRespuesta);
	}
}
