package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.PlantillaCopiaOficioDto;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaCopiaOficio;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PlantillaCopiaOficioRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.UserRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.PlantillaCopiaOficioMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.PlantillaCopiaOficioService;

@Service("plantillaCopiaOficioServiceImpl")
@Transactional(readOnly = true)
public class PlantillaCopiaOficioServiceImpl implements PlantillaCopiaOficioService {
	@Autowired
	PlantillaCopiaOficioRepository plantillaCopiaOficioRepository;

	@Autowired
	UserRepository userRepository;

	@Autowired
	AnuenciaRepository anuenciaRepository;

	private PlantillaCopiaOficioMapperImpl impl = new PlantillaCopiaOficioMapperImpl();

	@Override
	@Transactional(readOnly = false)
	public PlantillaCopiaOficioDto guardar(PlantillaCopiaOficioDto PlantillaCopiaOficioDto) {

		PlantillaCopiaOficio saveObj = plantillaCopiaOficioRepository.save(this.convertEntity(PlantillaCopiaOficioDto));

		return this.impl.mapPlantillaCopiaOficio(saveObj);
	}

	@Override
	@Transactional(readOnly = false)
	public PlantillaCopiaOficioDto actualizar(PlantillaCopiaOficioDto PlantillaCopiaOficioDto, Long id_Plantilla) {
		Optional<PlantillaCopiaOficio> plantilla = plantillaCopiaOficioRepository.findById(id_Plantilla);

		if (!plantilla.isPresent()) {
			throw new RuntimeException("La Plantilla con id :" + " " + id_Plantilla + " " + "no existe");
		}

		PlantillaCopiaOficio updateObj = plantillaCopiaOficioRepository.save(this.convertEntity(PlantillaCopiaOficioDto));

		return this.impl.mapPlantillaCopiaOficio(updateObj);
	}

	@Override
	@Transactional(readOnly = false)
	public void eliminar(Long id) {
		Optional<PlantillaCopiaOficio> plantilla = plantillaCopiaOficioRepository.findById(id);
		
		if (!plantilla.isPresent()) {
			throw new RuntimeException("La Plantilla con id :" + " " + id + " " + "no existe");
		}

		plantillaCopiaOficioRepository.delete(plantilla.get());
	}

	@Override
	public PlantillaCopiaOficioDto getById(Long id) {
		Optional<PlantillaCopiaOficio> plantilla = plantillaCopiaOficioRepository.findById(id);
		
		if (!plantilla.isPresent()) {
			throw new RuntimeException("La Plantilla con id :" + " " + id + " " + "no existe");
		}
		
		return this.impl.mapPlantillaCopiaOficio(plantilla.get());
	}

	@Override
	public List<PlantillaCopiaOficioDto> list(Long IdAnuencia, String tipo) {
		Optional<Anuencia> anuencia = anuenciaRepository.findById(IdAnuencia);

		if (!anuencia.isPresent())
			throw new RuntimeException("No se encontró la anuencia  => " + IdAnuencia);
		
		List<PlantillaCopiaOficio> listaConCopia = plantillaCopiaOficioRepository.findByAnuenciaAndTipo(anuencia.get(),tipo);
		
		
		return this.impl.listaConCopia(listaConCopia);
	}

	@Transactional
	public PlantillaCopiaOficio convertEntity(PlantillaCopiaOficioDto plantilla) {
		User usuario = null;
		Optional<Anuencia> anuencia = null;

		if (plantilla.getUsuario() != null) {
			usuario = userRepository.findByUsuario(plantilla.getUsuario().getUsuario());

			if (usuario == null) {
				throw new RuntimeException(
						"No se encontró el usuario enlace  => " + plantilla.getUsuario().getUsuario());
			}
		}

		anuencia = anuenciaRepository.findById(plantilla.getIdAnuencia());

		if (!anuencia.isPresent())
			throw new RuntimeException("No se encontró la anuencia  => " + plantilla.getId());

		return impl.populatePlantillaCopiaOficio(plantilla, usuario, anuencia.get());
	}
}
