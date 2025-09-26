package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaOficioRespuestaConCopiaDto;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaOficio;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaOficioRespuestaConCopia;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaSolicitud;
import mx.gob.tabasco.sa.anuencia.data.repository.PlantillaOficioRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PlantillaOficioRespuestaConCopiaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PlantillaSolicitudRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.PlantillaOficioRespuestaConCopiaMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.PlantillaOficioRespuestaConCopiaService;

@Service("plantillaOficioRespuestaConCopiaServiceImpl")
@Transactional(readOnly = true)
public class PlantillaOficioRespuestaConCopiaServiceImpl implements PlantillaOficioRespuestaConCopiaService {
	@Autowired
	PlantillaOficioRespuestaConCopiaRepository plantillaRepository;

	@Autowired
	PlantillaOficioRepository plantillaOficioRepository;

	@Autowired
	PlantillaSolicitudRepository plantillaSolicitudRepository;
	
	private PlantillaOficioRespuestaConCopiaMapperImpl impl = new PlantillaOficioRespuestaConCopiaMapperImpl();

	@Override
	@Transactional
	public PlantillaOficioRespuestaConCopiaDto guardar(PlantillaOficioRespuestaConCopiaDto plantilla) {
		PlantillaOficioRespuestaConCopia saveObj = plantillaRepository.save(this.convertEntity(plantilla));
		return this.impl.mapPlantillaOficioRespuestaConCopia(saveObj);

	}

	@Override
	@Transactional
	public PlantillaOficioRespuestaConCopiaDto actualizar(PlantillaOficioRespuestaConCopiaDto plantilla, Long id) {
		Optional<PlantillaOficioRespuestaConCopia> consultaValidaPlantilla = plantillaRepository.findById(id);

		if (!consultaValidaPlantilla.isPresent()) {
			throw new RuntimeException("No se encontro objeto con id :" + " " + id + " " + "no existe");
		}
		
		PlantillaOficioRespuestaConCopia saveObj = plantillaRepository.save(this.convertEntity(plantilla));
		
		return this.impl.mapPlantillaOficioRespuestaConCopia(saveObj);
	}

	@Override
	@Transactional
	public PlantillaOficioRespuestaConCopiaDto eliminar(Long id) {
		Optional<PlantillaOficioRespuestaConCopia> paquete = plantillaRepository.findById(id);
		
		if (!paquete.isPresent()) {
			throw new RuntimeException("No se obtuvo con id: " + id);
		}
		
		plantillaRepository.delete(paquete.get());
		
		return this.impl.mapPlantillaOficioRespuestaConCopia(paquete.get());
	}

	@Override
	@Transactional
	public PlantillaOficioRespuestaConCopiaDto getById(Long id) {
		Optional<PlantillaOficioRespuestaConCopia> consulta = plantillaRepository.findById(id);

		if (!consulta.isPresent()) {
			throw new RuntimeException("La Plantilla Oficio con id :" + " " + id + " " + "no existe");
		}

		return this.impl.mapPlantillaOficioRespuestaConCopia(consulta.get());
	}

	@Override
	public List<PlantillaOficioRespuestaConCopiaDto> list(Long idPlantilla) {
		
		Optional<PlantillaOficio> plantillaOficio = plantillaOficioRepository.findById(idPlantilla);
		
		List<PlantillaOficioRespuestaConCopia> listaConCopia = plantillaRepository.findByPlantillaOficioOrderByOrdenAsc(plantillaOficio.get());

		return this.impl.listaPlantillaOficioRespuestaConCopia(listaConCopia);
	}


	
	@Transactional
	public PlantillaOficioRespuestaConCopia convertEntity(PlantillaOficioRespuestaConCopiaDto plantilla) {
		Optional<PlantillaOficio> plantillaOficio = null;

		if (plantilla.getIdPlantillaOficio() != null) {
			plantillaOficio = plantillaOficioRepository.findById(plantilla.getIdPlantillaOficio());

			if (plantillaOficio == null) {
				throw new RuntimeException("No se encontro la plantilla Oficio => " + plantilla.getIdPlantillaOficio());
			}
		}

		return impl.populatePlantillaOficioRespuestaConCopia(plantilla,
				plantillaOficio != null ? plantillaOficio.get() : null);
	}

	@Override
	public List<PlantillaOficioRespuestaConCopiaDto> listConCopiaSolicitud(Long idPlantillaSolicitud) {
		Optional<PlantillaSolicitud> platillaSolicitud = this.plantillaSolicitudRepository.findById(idPlantillaSolicitud);
		
		List<PlantillaOficioRespuestaConCopia> listaConCopia = plantillaRepository.findByPlantillaSolicitud(platillaSolicitud.get());

		return this.impl.listaPlantillaOficioRespuestaConCopia(listaConCopia);
	}
}
