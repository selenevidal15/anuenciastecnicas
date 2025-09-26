package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import mx.gob.tabasco.sa.anuencia.data.dto.MunicipioDto;
import mx.gob.tabasco.sa.anuencia.data.model.EntidadFederativa;
import mx.gob.tabasco.sa.anuencia.data.model.Municipio;
import mx.gob.tabasco.sa.anuencia.data.repository.EntidadFederativaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.MunicipioRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.MunicipioMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.MunicipioService;

@Service("municipioServiceImpl")
@Transactional(readOnly = true)
public class MunicipioServiceImpl implements MunicipioService {

	MunicipioMapperImpl municipioMapperImpl = new MunicipioMapperImpl();
	
	@Autowired
	MunicipioRepository municipioRepository;
	
	@Autowired
	EntidadFederativaRepository entidadFederativaRepository;
	
	@Override
	public List<MunicipioDto> list() {
		
		List<Municipio> listaMunicipios = municipioRepository.findAll();
		
		return this.municipioMapperImpl.mapListaMunicipios(listaMunicipios);
	}

	@Override
	public List<MunicipioDto> getByEntidadFederativa(Long idEntidadFederativa) {
		
		if(StringUtils.isEmpty(idEntidadFederativa)) {
			throw new RuntimeException("No se obtuvo el id de la entidad federativa para poder obtener sus municipios");
		}
		
		Optional<EntidadFederativa> entidadFederativaConsulta = entidadFederativaRepository.findById(idEntidadFederativa);
		
		if(!entidadFederativaConsulta.isPresent()) {
			throw new RuntimeException("No se obtuvo la consulta de la entidad federativa.");
		}
		
		List<Municipio> municipios = municipioRepository.findByEntidadFederativa(entidadFederativaConsulta.get());
		
		return municipioMapperImpl.mapListaMunicipios(municipios);
	}

	@Override
	public MunicipioDto getById(Long idMunicipio) {
		Optional<Municipio> municipio = municipioRepository.findById(idMunicipio);

		if (!municipio.isPresent()) {
			throw new RuntimeException("El área administrativa con id: " + idMunicipio + " no existe.");
		}

		return this.municipioMapperImpl.mapMunicipio(municipio.get());
	}

}
