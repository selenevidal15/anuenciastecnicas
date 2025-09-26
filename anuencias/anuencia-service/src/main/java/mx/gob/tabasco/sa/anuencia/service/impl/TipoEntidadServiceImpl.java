package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.TipoEntidadDto;
import mx.gob.tabasco.sa.anuencia.data.model.TipoEntidad;
import mx.gob.tabasco.sa.anuencia.data.repository.TipoEntidadRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.TipoEntidadMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.TipoEntidadService;

@Service("tipoEntidadServiceImpl")
@Transactional(readOnly = true)
public class TipoEntidadServiceImpl implements TipoEntidadService {

	TipoEntidadMapperImpl tipoEntidadMapperIml = new TipoEntidadMapperImpl();
	
	@Autowired
	TipoEntidadRepository tipoEntidadRepository;
	
	@Override
	public List<TipoEntidadDto> list() {
		List<TipoEntidad> listaTiposEntidad = tipoEntidadRepository.findAll();
		return tipoEntidadMapperIml.mapListaTiposEntidad(listaTiposEntidad);
	}

}
