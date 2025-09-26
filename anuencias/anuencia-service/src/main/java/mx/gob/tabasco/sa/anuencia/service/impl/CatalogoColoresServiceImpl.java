package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoColoresDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoColores;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoColoresRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.CatalogoColoresMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.CatalogoColoresService;

@Service("catalogoColoresServiceImpl")
@Transactional(readOnly = true)
public class CatalogoColoresServiceImpl implements CatalogoColoresService {

	private CatalogoColoresMapperImpl catalogoColoresMapperImpl = new CatalogoColoresMapperImpl();

	@Autowired
	CatalogoColoresRepository catalogoColoresRepository;

	@Override
	@Transactional(readOnly = false)
	public CatalogoColoresDto guardar(CatalogoColoresDto catalogoColoresDto) {
		catalogoColoresDto.setActivo(Boolean.TRUE);

		CatalogoColores catalogoColores = catalogoColoresRepository
				.save(catalogoColoresMapperImpl.populateCatalogoColoreS(catalogoColoresDto));

		return catalogoColoresMapperImpl.mapCatalogoColores(catalogoColores);
	}

	@Override
	@Transactional(readOnly = false)
	public CatalogoColoresDto actualizar(Long id, CatalogoColoresDto catalogoColoresDto) {

		Optional<CatalogoColores> color = catalogoColoresRepository.findById(id);

		if (!color.isPresent()) {
			throw new RuntimeException("El color con id " + id + " no existe");
		}

		CatalogoColores catalogoColores = catalogoColoresRepository
				.save(catalogoColoresMapperImpl.populateCatalogoColoreS(catalogoColoresDto));

		return catalogoColoresMapperImpl.mapCatalogoColores(catalogoColores);
	}

	@Override
	public CatalogoColoresDto getById(Long id) {

		Optional<CatalogoColores> color = catalogoColoresRepository.findById(id);

		if (!color.isPresent()) {
			throw new RuntimeException("El color con id " + id + " no existe");
		}

		return catalogoColoresMapperImpl.mapCatalogoColores(color.get());
	}

	@Override
	public List<CatalogoColoresDto> list() {
		CatalogoColores color = new CatalogoColores();
		color.setActivo(Boolean.TRUE);
		
	
		List<CatalogoColores> catalogoColores = catalogoColoresRepository.findAll(Example.of(color));

		return catalogoColoresMapperImpl.mapListaCatalogoColores(catalogoColores);
	}
	
	@Override
	public List<CatalogoColoresDto> listAll() {

		List<CatalogoColores> catalogoColores = catalogoColoresRepository.findAll();

		return catalogoColoresMapperImpl.mapListaCatalogoColores(catalogoColores);
	}

}
