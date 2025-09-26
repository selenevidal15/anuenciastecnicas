package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.EntidadFederativaDto;
import mx.gob.tabasco.sa.anuencia.data.model.EntidadFederativa;
import mx.gob.tabasco.sa.anuencia.data.repository.EntidadFederativaRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.EntidadFederativaMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.EntidadFederativaService;

@Service("entidadFederativaServiceImpl")
@Transactional(readOnly = true)
public class EntidadFederativaServiceImpl implements EntidadFederativaService {
	
	EntidadFederativaMapperImpl entidadFederativaMapperImpl = new EntidadFederativaMapperImpl();
	
	@Autowired
	private EntidadFederativaRepository entidadFederativaRepository;

	@Override
	public List<EntidadFederativaDto> list() {
		
		List<EntidadFederativa> entidadesFederativas = entidadFederativaRepository.findAll();

		return this.entidadFederativaMapperImpl.mapEntidadesFederativas(entidadesFederativas);
	}

	@Override
	public EntidadFederativaDto getById(Long idEntidadFederativa) {
		Optional<EntidadFederativa> entidadFederativa = entidadFederativaRepository.findById(idEntidadFederativa);

		if (!entidadFederativa.isPresent()) {
			throw new RuntimeException("El área administrativa con id: " + idEntidadFederativa + " no existe.");
		}

		return this.entidadFederativaMapperImpl.mapEntidadFederativa(entidadFederativa.get());
	}

}
