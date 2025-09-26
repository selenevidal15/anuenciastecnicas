package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.TipoDocumentoDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoColores;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.data.model.TipoDocumento;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoColoresRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoImagenesRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.TipoDocumentoRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.TipoDocumentoMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.TipoDocumentoService;

@Service("tipoDocumentoServiceImpl")
@Transactional(readOnly = true)
public class TipoDocumentoServiceImpl implements TipoDocumentoService {

	TipoDocumentoMapperImpl tipoDocumentoMapperImpl = new TipoDocumentoMapperImpl();

	@Autowired
	TipoDocumentoRepository tipoDocumentoRepository;

	@Autowired
	CatalogoImagenesRepository catalogoImagenesRepository;

	@Autowired
	CatalogoColoresRepository catalogoColoresRepository;

	@Override
	@Transactional(readOnly = false)
	public TipoDocumentoDto guardar(TipoDocumentoDto tipoDocumentoDto) {

		TipoDocumento tipoDocumento = tipoDocumentoRepository.save(convertEntity(tipoDocumentoDto));

		return tipoDocumentoMapperImpl.mapTipoDocumento(tipoDocumento);
	}

	@Override
	@Transactional(readOnly = false)
	public TipoDocumentoDto actualizar(Long id, TipoDocumentoDto tipoDocumentoDto) {

		Optional<TipoDocumento> tipoDocumento = tipoDocumentoRepository.findById(id);

		if (!tipoDocumento.isPresent()) {
			throw new RuntimeException("No se encontró el tipo de documento:  " + tipoDocumentoDto.getDescripcion());
		}

		TipoDocumento tipoDocumentoObj = tipoDocumentoRepository.save(convertEntity(tipoDocumentoDto));

		return tipoDocumentoMapperImpl.mapTipoDocumento(tipoDocumentoObj);
	}

	@Override
	public TipoDocumentoDto getById(Long id) {

		Optional<TipoDocumento> tipoDocumento = tipoDocumentoRepository.findById(id);

		if (!tipoDocumento.isPresent()) {
			throw new RuntimeException("El Tipo de Documento con id : " + id + " no existe");
		}

		return tipoDocumentoMapperImpl.mapTipoDocumento(tipoDocumento.get());
	}

	@Override
	public List<TipoDocumentoDto> list() {
		TipoDocumento tipoDocumento = new TipoDocumento();
		tipoDocumento.setActivo(true);

		List<TipoDocumento> listaTiposDocumento = tipoDocumentoRepository.findAll(Example.of(tipoDocumento));

		return tipoDocumentoMapperImpl.mapListaTiposDocumento(listaTiposDocumento);
	}
	
	@Override
	public List<TipoDocumentoDto> listAll() {

		List<TipoDocumento> listaTiposDocumento = tipoDocumentoRepository.findAll();

		return tipoDocumentoMapperImpl.mapListaTiposDocumento(listaTiposDocumento);
	}

	@Transactional
	public TipoDocumento convertEntity(TipoDocumentoDto tipoDocumentoDto) {
		Optional<CatalogoImagenes> imagen = null;
		Optional<CatalogoColores> color = null;

		if (tipoDocumentoDto.getImagen() != null && tipoDocumentoDto.getImagen().getId() != null) {
			imagen = catalogoImagenesRepository.findById(tipoDocumentoDto.getImagen().getId());
		}

		if (tipoDocumentoDto.getColor() != null && tipoDocumentoDto.getColor().getId() != null) {
			color = catalogoColoresRepository.findById(tipoDocumentoDto.getColor().getId());
		}

		return tipoDocumentoMapperImpl.populateTipoDocumento(tipoDocumentoDto, color != null ? color.get() : null,
				imagen != null ? imagen.get() : null);
	}
	
	@Override
	@Transactional
	public TipoDocumentoDto eliminarImagen(Long id) {
		
		TipoDocumentoDto tipoDocumentoDto = this.getById(id);
		tipoDocumentoDto.setImagen(null);
		
		return this.actualizar(id, tipoDocumentoDto);
	}

}
