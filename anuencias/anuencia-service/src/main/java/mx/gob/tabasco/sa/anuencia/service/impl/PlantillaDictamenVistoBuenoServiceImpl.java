package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaDictamenVistoBuenoDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaDictamenVistoBueno;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoImagenesRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PlantillaDictamenVistoBuenoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.UserRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.PlantillaDictamenVistoBuenoMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.PlantillaDictamenVistoBuenoService;

@Service("plantillaDictamenVistoBuenoServiceImpl")
@Transactional(readOnly = true)
public class PlantillaDictamenVistoBuenoServiceImpl implements PlantillaDictamenVistoBuenoService {
	@Autowired
	PlantillaDictamenVistoBuenoRepository plantillaDictamenVistoBuenoRepository;

	@Autowired
	UserRepository userRepository;

	@Autowired
	private CatalogoImagenesRepository imagenRepository;
	
	private PlantillaDictamenVistoBuenoMapperImpl impl = new PlantillaDictamenVistoBuenoMapperImpl();

	@Override
	@Transactional(readOnly = false)
	public PlantillaDictamenVistoBuenoDto guardar(PlantillaDictamenVistoBuenoDto plantillaDto) {
		plantillaDto.setFechaActualizacion(new Date());
		
		PlantillaDictamenVistoBueno saveObj = plantillaDictamenVistoBuenoRepository
				.save(this.convertEntity(plantillaDto));

		return this.impl.mapPlantillaDictamenVistoBueno(saveObj);
	}

	@Override
	@Transactional(readOnly = false)
	public PlantillaDictamenVistoBuenoDto actualizar(PlantillaDictamenVistoBuenoDto plantillaDto, Long id) {
		plantillaDto.setFechaActualizacion(new Date());
		
		Optional<PlantillaDictamenVistoBueno> plantillaDic = plantillaDictamenVistoBuenoRepository.findById(id);

		if (!plantillaDic.isPresent()) {
			throw new RuntimeException("La Plantilla Dictamen Visto Bueno con id :" + " " + id + " " + "no existe");
		}
		
	
		PlantillaDictamenVistoBueno updateObj = plantillaDictamenVistoBuenoRepository
				.save(this.convertEntity(plantillaDto));

		return this.impl.mapPlantillaDictamenVistoBueno(updateObj);
	}

	@Override
	@Transactional(readOnly = false)
	public PlantillaDictamenVistoBuenoDto getById(Long id) {
		Optional<PlantillaDictamenVistoBueno> plantillaDic = plantillaDictamenVistoBuenoRepository.findById(id);

		if (!plantillaDic.isPresent()) {
			throw new RuntimeException("La Plantilla Dictamen Visto Bueno con id :" + " " + id + " " + "no existe");
		}

		return this.impl.mapPlantillaDictamenVistoBueno(plantillaDic.get());
	}

	@Override
	public List<PlantillaDictamenVistoBuenoDto> list() {
		List<PlantillaDictamenVistoBueno> listaPlantillasVb = plantillaDictamenVistoBuenoRepository.findAll();
		
		return this.impl.listaPlantilla(listaPlantillasVb);
	}

	@Transactional
	public PlantillaDictamenVistoBueno convertEntity(PlantillaDictamenVistoBuenoDto plantilla) {
		User usuario = null;
		Optional<CatalogoImagenes> logo = null;

		if (plantilla.getUsuario() != null) {
			usuario = userRepository.findByUsuario(plantilla.getUsuario().getUsuario());

			if (usuario == null) {
				throw new RuntimeException(
						"No se encontró el usuario  => " + plantilla.getUsuario().getUsuario());
			}
			
			if(usuario.getAreaAdministrativa() == null) {
				throw new RuntimeException(
						"El usuario " +usuario.getNombreCompleto() +" no tiene asignado un area administrativa revise por favor");
			}
			
			if(usuario.getAreaAdministrativa().getMunicipio() == null) {
				throw new RuntimeException(
						"El usuario " +usuario.getNombreCompleto() +" no tiene asignado municipio.");
			}
		}

		if(plantilla.getIdLogo() != null) {
			logo = imagenRepository.findById(plantilla.getIdLogo());
			
			if (!logo.isPresent()) {
				throw new RuntimeException("No se encontró la imagen =>"+ plantilla.getIdLogo());
			}
			
		}
		
		

		return impl.populatePlantillaDictamenVistoBueno(plantilla, usuario, logo != null ?  logo.get(): null);
	}

}
