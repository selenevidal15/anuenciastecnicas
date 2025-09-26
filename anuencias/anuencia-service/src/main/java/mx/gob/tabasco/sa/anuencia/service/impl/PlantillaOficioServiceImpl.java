package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaOficioDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaOficio;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoImagenesRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PlantillaOficioRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.UserRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.PlantillaOficioMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.PlantillaOficioService;

@Service("plantillaOficioServiceImpl")
@Transactional(readOnly = true)
public class PlantillaOficioServiceImpl implements PlantillaOficioService {
	@Autowired
	PlantillaOficioRepository plantillaOficioRepository;

	private PlantillaOficioMapperImpl impl = new PlantillaOficioMapperImpl();

	@Autowired
	UserRepository userRepository;

	@Autowired
	private CatalogoImagenesRepository imagenRepository;

	@Override
	@Transactional(readOnly = false)
	public PlantillaOficioDto guardar(PlantillaOficioDto plantillaOficio) {		
		plantillaOficio.setActivo(Boolean.TRUE);
		PlantillaOficio saveObj = plantillaOficioRepository.save(this.convertEntity(plantillaOficio));

		return this.impl.mapPlantillaOficio(saveObj);
	}

	@Override
	@Transactional(readOnly = false)
	public PlantillaOficioDto actualizar(PlantillaOficioDto plantillaOficio, Long id) {
		Optional<PlantillaOficio> plantillaOfi = plantillaOficioRepository.findById(id);

		if (!plantillaOfi.isPresent()) {
			throw new RuntimeException("La Plantilla Oficio con id :" + " " + id + " " + "no existe");
		}	
		
		PlantillaOficio updateObj = plantillaOficioRepository.save(this.convertEntity(plantillaOficio));

		return this.impl.mapPlantillaOficio(updateObj);
	}

	@Override
	@Transactional(readOnly = false)
	public PlantillaOficioDto eliminar(Long id) {
		Optional<PlantillaOficio> plantillaOfi = plantillaOficioRepository.findById(id);

		if (!plantillaOfi.isPresent()) {
			throw new RuntimeException("La Plantilla Oficio con id :" + " " + id + " " + "no existe");
		}

		plantillaOficioRepository.delete(plantillaOfi.get());

		return this.impl.mapPlantillaOficio(plantillaOfi.get());
	}

	@Override
	public PlantillaOficioDto getById(Long id) {
		Optional<PlantillaOficio> plantillaOfi = plantillaOficioRepository.findById(id);

		if (!plantillaOfi.isPresent()) {
			throw new RuntimeException("La Plantilla Oficio con id :" + " " + id + " " + "no existe");
		}

		return this.impl.mapPlantillaOficio(plantillaOfi.get());
	}

	@Override
	public List<PlantillaOficioDto> list() {
		List<PlantillaOficio> listaOficios = plantillaOficioRepository.findAll();

		return this.impl.listaOficio(listaOficios);
	}

	@Transactional
	public PlantillaOficio convertEntity(PlantillaOficioDto plantillaOficiodDto) {
		User usuario = null;
		Optional<CatalogoImagenes> logo = null;

		if (plantillaOficiodDto.getUsuario() != null) {
			usuario = userRepository.findByUsuario(plantillaOficiodDto.getUsuario().getUsuario());

			if (usuario == null) {
				throw new RuntimeException(
						"No se encontró el usuario enlace  => " + plantillaOficiodDto.getUsuario().getUsuario());
			}
			
			if(usuario.getAreaAdministrativa() == null) {
				throw new RuntimeException(
						"El usuario " +usuario.getNombreCompleto() +" no tiene asignado un area administrativa revise por favor");
			}
			
			if(usuario.getAreaAdministrativa().getMunicipio() == null) {
				throw new RuntimeException(
						"El usuario " + usuario.getNombreCompleto() +" no tiene asignado municipio.");
			}
		}

		
		if(plantillaOficiodDto.getIdLogo() != null) {
			logo = imagenRepository.findById(plantillaOficiodDto.getIdLogo());
			
			if (!logo.isPresent()) {
				throw new RuntimeException("No se encontró la imagen =>"+ plantillaOficiodDto.getIdLogo());
			}
			
		}
		
		
		return impl.populatePlantillaOficio(plantillaOficiodDto, logo != null ? logo.get(): null, usuario);
	}
}
