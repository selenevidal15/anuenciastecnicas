package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaConCopiaDto;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaConCopia;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaConCopiaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.AnuenciaConCopiaMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.AnuenciaConCopiaService;

@Service("anuenciaConCopiaServiceImpl")
public class AnuenciaConCopiaServiceImpl implements AnuenciaConCopiaService {
	@Autowired
	AnuenciaConCopiaRepository anuenciaConCopiaRepository;

	@Autowired
	AnuenciaRepository anuenciaRepository;

	AnuenciaConCopiaMapperImpl anuenciaConCopiaMapperImpl = new AnuenciaConCopiaMapperImpl();

	@Override
	public AnuenciaConCopiaDto guardar(AnuenciaConCopiaDto anuenciaConCopiaDto) {
		// TODO Auto-generated method stub
		AnuenciaConCopia anuenciaConCopia = new AnuenciaConCopia();

		Optional<Anuencia> anuencia = anuenciaRepository.findById(anuenciaConCopiaDto.getIdAnuencia());

		anuenciaConCopia = anuenciaConCopiaMapperImpl.populate(anuenciaConCopiaDto, anuencia.get());

		anuenciaConCopiaRepository.save(anuenciaConCopia);

		return anuenciaConCopiaMapperImpl.map(anuenciaConCopia);
	}

	@Override
	public AnuenciaConCopiaDto actualizar(AnuenciaConCopiaDto anuenciaConCopiaDto) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<AnuenciaConCopiaDto> listaByAnuencia(Long idAnuencia) {
		// TODO Auto-generated method stub
		List<AnuenciaConCopiaDto> listaResponse = new ArrayList<>();
		Optional<Anuencia> anuencia = anuenciaRepository.findById(idAnuencia);

		List<AnuenciaConCopia> listaConsulta = anuenciaConCopiaRepository.findByAnuencia(anuencia.get());

		if (!listaConsulta.isEmpty()) {
			listaResponse.addAll(anuenciaConCopiaMapperImpl.mapList(listaConsulta));
		}

		return listaResponse;
	}

}
