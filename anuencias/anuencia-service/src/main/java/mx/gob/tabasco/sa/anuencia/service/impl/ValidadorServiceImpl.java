package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.ValidadorDto;
import mx.gob.tabasco.sa.anuencia.data.model.Validador;
import mx.gob.tabasco.sa.anuencia.data.repository.ValidadorRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.ValidadorMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.ValidadorService;

@Service("validadorServiceImpl")
public class ValidadorServiceImpl implements ValidadorService{
	
	private ValidadorMapperImpl validadorMapperImpl = new ValidadorMapperImpl();
	
	@Autowired
	private	ValidadorRepository validadorRepository;

	@Override
	@Transactional(readOnly = true)
	public List<ValidadorDto> obtenerUsuariosValidadores() {
		List<ValidadorDto> listaRespuesta = new ArrayList<ValidadorDto>();
		List<Validador> listaConsulta = validadorRepository.findAll();
		listaConsulta = listaConsulta.stream().map(validador -> {			
			return validador;
		}).collect(Collectors.toList());
						
		if (!listaConsulta.isEmpty()) {
			listaRespuesta.addAll(validadorMapperImpl.mapValidadores(listaConsulta));
		}
		
		return listaRespuesta;
	}

}
