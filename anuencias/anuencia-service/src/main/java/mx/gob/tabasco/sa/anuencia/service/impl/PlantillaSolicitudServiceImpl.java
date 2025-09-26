package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaSolicitudDto;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaSolicitud;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.repository.PlantillaSolicitudRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.UserRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.PlantillaSolicitudMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.PlantillaSolicitudService;

@Service("plantillaSolicitudServiceImpl")
@Transactional(readOnly = true)
public class PlantillaSolicitudServiceImpl  implements PlantillaSolicitudService{
	@Autowired
	PlantillaSolicitudRepository plantillaSolicitudRepository;

	private PlantillaSolicitudMapperImpl impl = new PlantillaSolicitudMapperImpl();

	@Autowired
	UserRepository userRepository;
	
	@Override
	@Transactional(readOnly = false)
	public PlantillaSolicitudDto guardar(PlantillaSolicitudDto plantilla) {		
		plantilla.setActivo(Boolean.TRUE);
		PlantillaSolicitud saveObj = plantillaSolicitudRepository.save(this.convertEntity(plantilla));

		return this.impl.mapPlantillaSolicitud(saveObj);
	}

	@Override
	@Transactional(readOnly = false)
	public PlantillaSolicitudDto actualizar(PlantillaSolicitudDto plantilla, Long id) {		
		Optional<PlantillaSolicitud> plantillaOfi = plantillaSolicitudRepository.findById(id);

		if (!plantillaOfi.isPresent()) {
			throw new RuntimeException("La Plantilla Oficio con id :" + " " + id + " " + "no existe");
		}

		PlantillaSolicitud updateObj = plantillaSolicitudRepository.save(this.convertEntity(plantilla));

		return this.impl.mapPlantillaSolicitud(updateObj);
	}

	@Override
	@Transactional(readOnly = false)
	public PlantillaSolicitudDto eliminar(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	@Transactional(readOnly = false)
	public PlantillaSolicitudDto getById(Long id) {
		Optional<PlantillaSolicitud> plantillaOfi = plantillaSolicitudRepository.findById(id);

		if (!plantillaOfi.isPresent()) {
			throw new RuntimeException("La Plantilla Oficio con id :" + " " + id + " " + "no existe");
		}

		return this.impl.mapPlantillaSolicitud(plantillaOfi.get());
	}

	@Override
	public List<PlantillaSolicitudDto> list() {
		List<PlantillaSolicitud> listaOficios = plantillaSolicitudRepository.findAll();

		return this.impl.list(listaOficios);
	}
	

	
	@Transactional
	public PlantillaSolicitud convertEntity(PlantillaSolicitudDto plantillaSolicitudDto) {
		User usuarioDestinario = null;
		User usuarioAtencion = null;

		if (plantillaSolicitudDto.getUsuarioDestinatario() != null) {
			usuarioDestinario = userRepository.findByUsuario(plantillaSolicitudDto.getUsuarioDestinatario().getUsuario());

			if (usuarioDestinario == null) {
				throw new RuntimeException(
						"No se encontró el usuario destinario  => " + plantillaSolicitudDto.getUsuarioDestinatario().getUsuario());
			}
			
			if(usuarioDestinario.getAreaAdministrativa() == null) {
				throw new RuntimeException(
						"El usuario " + usuarioDestinario.getNombreCompleto() +" no tiene asignado un area administrativa revise por favor");
			}
			
			if( usuarioDestinario.getAreaAdministrativa().getMunicipio() == null) {
				throw new RuntimeException(
						"El usuario " + usuarioDestinario.getNombreCompleto() +" no tiene asignado municipio.");
			}
		}

		if (plantillaSolicitudDto.getUsuarioDestinatarioAtencion() != null) {
			usuarioAtencion = userRepository.findByUsuario(plantillaSolicitudDto.getUsuarioDestinatarioAtencion().getUsuario());

			if (usuarioAtencion == null) {
				throw new RuntimeException(
						"No se encontró el usuario atencio  => " + plantillaSolicitudDto.getUsuarioDestinatarioAtencion().getUsuario());
			}
			
			if(usuarioAtencion.getAreaAdministrativa() == null) {
				throw new RuntimeException(
						"El usuario" + usuarioAtencion.getNombreCompleto() +" no tiene asignado un area administrativa revise por favor");
			}
			
			if( usuarioDestinario.getAreaAdministrativa().getMunicipio() == null) {
				throw new RuntimeException(
						"El usuario" + usuarioAtencion.getNombreCompleto() +" no tiene asignado municipio.");
			}
		}
		
		return impl.populatePlantillaSolicitud(plantillaSolicitudDto, usuarioDestinario, usuarioAtencion);
	}

}
