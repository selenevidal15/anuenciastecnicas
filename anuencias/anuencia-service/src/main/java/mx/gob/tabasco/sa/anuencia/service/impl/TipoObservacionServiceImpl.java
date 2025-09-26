package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.TipoObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.model.TipoObservacion;
import mx.gob.tabasco.sa.anuencia.data.repository.TipoObservacionRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.TipoObservacionMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.TipoObservacionService;

@Service("tipoObservacionServiceImpl")
@Transactional(readOnly = true)
public class TipoObservacionServiceImpl implements TipoObservacionService {

	@Autowired
	TipoObservacionRepository tipoObservacionRepository;
	
	TipoObservacionMapperImpl tipoMapperImpl = new TipoObservacionMapperImpl();
	
	@Override
	@Transactional
	public TipoObservacionDto guardar(TipoObservacionDto tipoObservacionDto) {
		tipoObservacionDto.setActivo(Boolean.TRUE);
		tipoObservacionDto.setEditable(Boolean.TRUE);
		tipoObservacionDto.setDescripcionTipo(tipoObservacionDto.getFormatoSalida());
				
		TipoObservacion savetipoObservacion = tipoObservacionRepository.save(this.convertEntity(tipoObservacionDto));
		
		return this.tipoMapperImpl.mapTipoObservacion(savetipoObservacion);
		
	}
	
	@Override
	@Transactional
	public TipoObservacionDto actualizar(TipoObservacionDto tipoObservacionDto, Long id) {
		Optional<TipoObservacion> consultaTipoObservacion = this.tipoObservacionRepository.findById(id);
		
		if(!consultaTipoObservacion.isPresent()) {
			throw new RuntimeException("No se encontró tipo observación con el id  => " + id);
		}
		
		TipoObservacion saveTipoOnservacion = this.tipoObservacionRepository.save(this.convertEntity(tipoObservacionDto));

		return this.tipoMapperImpl.mapTipoObservacion(saveTipoOnservacion);
	}
	
	@Override
	public TipoObservacionDto getById(Long id) {

		Optional<TipoObservacion> tipoObservacion = this.tipoObservacionRepository.findById(id);
		
		if(!tipoObservacion.isPresent()) {
			throw new RuntimeException("No se encontró el tipo de observación con el id  => " + id);
		}
		
		return tipoMapperImpl.mapTipoObservacion(tipoObservacion.get());
	}
	
	
	
	@Transactional
	public TipoObservacion convertEntity(TipoObservacionDto tipoObservacionDto) {

		return tipoMapperImpl.populateTipoObservacion(tipoObservacionDto);
	}

	
	@Override
	public List<TipoObservacionDto> list() {
		 
		TipoObservacion tipo = new TipoObservacion();
		tipo.setActivo(Boolean.TRUE);
		tipo.setEditable(Boolean.TRUE);
		
		List<TipoObservacion> lista  = tipoObservacionRepository.findAll(Example.of(tipo));
		
		return tipoMapperImpl.mapTipoObservaciones(lista);
	}
	
	
	@Override
	public List<TipoObservacionDto> listAll() {
		
		List<TipoObservacion> lista  = tipoObservacionRepository.findAll();
		
		return tipoMapperImpl.mapTipoObservaciones(lista);
	}


}
