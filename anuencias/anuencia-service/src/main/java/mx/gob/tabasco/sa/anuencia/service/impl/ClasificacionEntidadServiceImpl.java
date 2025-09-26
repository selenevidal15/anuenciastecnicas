package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.ClasificacionEntidadDto;
import mx.gob.tabasco.sa.anuencia.data.model.ClasificacionEntidad;
import mx.gob.tabasco.sa.anuencia.data.repository.ClasificacionEntidadRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.ClasificacionEntidadMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.ClasificacionEntidadService;

@Service("clasificacionEntidadServiceImpl")
@Transactional(readOnly = true)
public class ClasificacionEntidadServiceImpl implements ClasificacionEntidadService {
	
	ClasificacionEntidadMapperImpl clasifEntidadMapperImpl = new ClasificacionEntidadMapperImpl();
	
	@Autowired
	ClasificacionEntidadRepository clasificacionRepository;

	@Override
	public List<ClasificacionEntidadDto> list() {
		List<ClasificacionEntidad> listaClasificacionEntidad = clasificacionRepository.findAll();
		return clasifEntidadMapperImpl.mapListaClasificacionEntidad(listaClasificacionEntidad);
	}

}
