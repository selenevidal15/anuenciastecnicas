package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.UnidadMedidaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoUnidadMedida;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoSubCategoriaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoUnidadMedidaRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.UnidadMedidaMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.UnidadMedidaService;

@Service("unidadMedidaServiceImpl")
@Transactional(readOnly = true)
public class UnidadMedidaServiceImpl implements UnidadMedidaService {
	
	@Autowired
	CatalogoUnidadMedidaRepository catalogoUnidadMedidaRepository;
	
	@Autowired
	CatalogoSubCategoriaRepository catalogoSubCategoriaRepository;
	private UnidadMedidaMapperImpl unidadMedidaMapperImpl = new UnidadMedidaMapperImpl();
	
	@Override
	@Transactional
	public UnidadMedidaDto guardar(UnidadMedidaDto unidadMedidaDto) {
		unidadMedidaDto.setActivo(Boolean.TRUE);
		CatalogoUnidadMedida saveUnidadM = this.catalogoUnidadMedidaRepository.save(this.convertEntity(unidadMedidaDto));

		return this.unidadMedidaMapperImpl.mapUnidadMedida(saveUnidadM);
	}

	@Override
	@Transactional
	public UnidadMedidaDto actualizar(UnidadMedidaDto unidadMedidaDto, Long id) {
		Optional<CatalogoUnidadMedida> consultaUnidadMedida = this.catalogoUnidadMedidaRepository.findById(id);
		
		if(!consultaUnidadMedida.isPresent()) {
			throw new RuntimeException("No se encontró la unidad de medida con el id  => " + id);
		}
		
		CatalogoUnidadMedida saveUnidadM = this.catalogoUnidadMedidaRepository.save(this.convertEntity(unidadMedidaDto));

		return this.unidadMedidaMapperImpl.mapUnidadMedida(saveUnidadM);
	}
	
	@Override
	public UnidadMedidaDto getById(Long id) {

		Optional<CatalogoUnidadMedida> catalogoUnidadMedida = this.catalogoUnidadMedidaRepository.findById(id);
		
		if(!catalogoUnidadMedida.isPresent()) {
			throw new RuntimeException("No se encontró la unidad de medida con el id  => " + id);
		}
		
		return unidadMedidaMapperImpl.mapUnidadMedida(catalogoUnidadMedida.get());
	}
	
	@Override
	public List<UnidadMedidaDto> list() {
		// TODO Auto-generated method stub
		List<UnidadMedidaDto> unidadMedidaDtos = new ArrayList<UnidadMedidaDto>();
		
		CatalogoUnidadMedida unidadMedida = new CatalogoUnidadMedida();
		unidadMedida.setActivo(true);
		
		List<CatalogoUnidadMedida> catalogoUnidadMedidas = catalogoUnidadMedidaRepository.findAll(Example.of(unidadMedida));
		
		if(!catalogoUnidadMedidas.isEmpty()) {
			unidadMedidaDtos = unidadMedidaMapperImpl.mapUnidadesMedida(catalogoUnidadMedidas);
		}
		
		return unidadMedidaDtos;
	}
	
	@Override
	public List<UnidadMedidaDto> listAll() {
		// TODO Auto-generated method stub
		List<UnidadMedidaDto> unidadMedidaDtos = new ArrayList<UnidadMedidaDto>();
		
		List<CatalogoUnidadMedida> catalogoUnidadMedidas = catalogoUnidadMedidaRepository.findAll();
		
		if(!catalogoUnidadMedidas.isEmpty()) {
			unidadMedidaDtos = unidadMedidaMapperImpl.mapUnidadesMedida(catalogoUnidadMedidas);
		}
		
		return unidadMedidaDtos;
	}
	
	@Transactional
	public CatalogoUnidadMedida convertEntity(UnidadMedidaDto unidadMedidaDto) {

		return unidadMedidaMapperImpl.populateUnidadMedida(unidadMedidaDto);
	}

}
