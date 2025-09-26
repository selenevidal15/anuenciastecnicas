package mx.gob.tabasco.sa.anuencia.service.impl;

import static mx.gob.tabasco.sa.anuencia.data.model.Foliacion.FOLIO_INTERNO_DICTAMEN;
import static mx.gob.tabasco.sa.anuencia.data.model.Foliacion.FOLIO_INTERNO_VISTOBUENO;
import static mx.gob.tabasco.sa.anuencia.data.model.Foliacion.FOLIO_SOLICITUD_DICTAMEN;
import static mx.gob.tabasco.sa.anuencia.data.model.Foliacion.FOLIO_SOLICITUD_VISTOBUENO;
import static mx.gob.tabasco.sa.anuencia.data.model.Foliacion.FOLIO_ANUENCIATECNICA;
import static mx.gob.tabasco.sa.anuencia.data.model.Foliacion.FOLIO_VISTOBUENO;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Formatter;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.Foliacion;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaDictamenVistoBueno;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.FoliacionRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PlantillaDictamenVistoBuenoRepository;
import mx.gob.tabasco.sa.anuencia.service.FoliacionService;

@Service("foliacionServiceImpl")
@Transactional(readOnly = true)
public class FoliacionServiceImpl implements FoliacionService {
	@Autowired
	FoliacionRepository foliacionRepository;

	@Autowired
	AnuenciaRepository anuenciaRepository;

	@Autowired
	PlantillaDictamenVistoBuenoRepository plantillaRepository;

	private Formatter formatter;

	@Override
	@Transactional
	public Long obtenerSecuencia(String tipoSecuencia) {
		Long secuenciaReturnTipo = null;

		Foliacion foliacion = foliacionRepository.findAll().get(0);

		if (tipoSecuencia.equals(FOLIO_INTERNO_DICTAMEN)) {
			secuenciaReturnTipo = foliacion.getFolioInternoDictamen() + 1;

		} else if (tipoSecuencia.equals(FOLIO_INTERNO_VISTOBUENO)) {
			secuenciaReturnTipo = foliacion.getFolioInternoVistoBueno() + 1;

		} else if (tipoSecuencia.equals(FOLIO_SOLICITUD_DICTAMEN)) {
			secuenciaReturnTipo = foliacion.getFolioSolicitudDictamen() + 1;

		} else if (tipoSecuencia.equals(FOLIO_SOLICITUD_VISTOBUENO)) {
			secuenciaReturnTipo = foliacion.getFolioSolicitudVistoBueno() + 1;

		} else if (tipoSecuencia.equals(FOLIO_ANUENCIATECNICA)) {
			secuenciaReturnTipo = foliacion.getFolioAnuenciaTecnica() + 1;

		} else if (tipoSecuencia.equals(FOLIO_VISTOBUENO)) {
			secuenciaReturnTipo = foliacion.getFolioVistoBueno() + 1;
		}

		foliacionRepository.updateFoliacion(foliacion.getId(), secuenciaReturnTipo, tipoSecuencia);

		return secuenciaReturnTipo;
	}

	@Override
	public String obtenerFoliacion(String tipo) {

		String folio = null;

		if (tipo.equals(FOLIO_INTERNO_DICTAMEN)) {
			folio = "FI-DIC-" + obtenerSecuencia(tipo);

		} else if (tipo.equals(FOLIO_INTERNO_VISTOBUENO)) {
			folio = "FI-VB-" + obtenerSecuencia(tipo);

		} else if (tipo.equals(FOLIO_SOLICITUD_DICTAMEN)) {
			folio = "FS-DIC-" + obtenerSecuencia(tipo);

		} else if (tipo.equals(FOLIO_SOLICITUD_VISTOBUENO)) {
			folio = "FS-VB-" + obtenerSecuencia(tipo);

		} else if (tipo.equals(FOLIO_ANUENCIATECNICA)) {
			folio = "F-DIC-" + obtenerSecuencia(tipo);

		} else if (tipo.equals(FOLIO_VISTOBUENO)) {
			folio = "F-VB-" + obtenerSecuencia(tipo);
		}

		return folio;
	}

	@Override
	public String obtenerFolioRespuesta(Anuencia anuencia) {
		formatter = new Formatter();

		Optional<PlantillaDictamenVistoBueno> plantilla = plantillaRepository
				.findByTipo(anuencia.getTipoAnuencia().getCodigo());

		Integer consecutivo = anuenciaRepository.countFolio(anuencia.getCatalogoEntidade(), anuencia.getTipoAnuencia());

		// SAIG/CMAIG/DGEITIC/A-YY/COD_ENT_SOL-CONSEC_ENT ------FOLIO PARA TIPO DICTAMEN
		// SAIG/CMAIG/DGEITIC/VB-YY/COD_ENT_SOL-CONSEC_ENT ------FOLIO PARA VB

		String numeroOficioRespuesta = plantilla.get().getFolioOficioRespuesta()
				.replace("YY", new SimpleDateFormat("yy").format(Calendar.getInstance().getTime()))
				.replace("COD_ENT_SOL",
						anuencia.getCatalogoAreaAdministrativa().getEntidadPropia() != null
								? anuencia.getCatalogoAreaAdministrativa().getEntidadPropia().getClaveEntidad()
								: anuencia.getCatalogoEntidade().getClaveEntidad())
				.replace("CONSEC_ENT", formatter.format("%03d", consecutivo + 1).toString());

		return numeroOficioRespuesta;
	}

}
