package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import mx.gob.tabasco.sa.anuencia.data.dto.SubtipoDocumentoDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoColores;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.data.model.SubtipoDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.TipoDocumento;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoColoresRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoImagenesRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.SubtipoDocumentoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.TipoDocumentoRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.SubtipoDocumentoMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.SubtipoDocumentoService;

@Service("subtipoDocumentoServiceImpl")
@Transactional(readOnly = true)
public class SubtipoDocumentoServiceImpl implements SubtipoDocumentoService {

	SubtipoDocumentoMapperImpl subtipoDocumentoMapperImpl = new SubtipoDocumentoMapperImpl();

	@Autowired
	CatalogoImagenesRepository catalogoImagenesRepository;

	@Autowired
	CatalogoColoresRepository catalogoColoresRepository;

	@Autowired
	SubtipoDocumentoRepository subtipoDocumentoRepository;

	@Autowired
	TipoDocumentoRepository tipoDocumentoRepository;

	@Override
	@Transactional(readOnly = false)
	public SubtipoDocumentoDto guardar(SubtipoDocumentoDto subtipoDocumentoDto) {

		SubtipoDocumento subtipoDocumento = subtipoDocumentoRepository.save(convertEntity(subtipoDocumentoDto));

		return subtipoDocumentoMapperImpl.mapSubtipoDocumento(subtipoDocumento);
	}

	@Override
	@Transactional(readOnly = false)
	public SubtipoDocumentoDto actualizar(Long id, SubtipoDocumentoDto subtipoDocumentoDto) {

		Optional<SubtipoDocumento> subtipoDocumentoConsulta = subtipoDocumentoRepository.findById(id);

		if (!subtipoDocumentoConsulta.isPresent()) {
			throw new RuntimeException("El Subtipo de Documento con id : " + id + " no existe");
		}

		SubtipoDocumento subtipoDocumento = subtipoDocumentoRepository.save(convertEntity(subtipoDocumentoDto));

		return subtipoDocumentoMapperImpl.mapSubtipoDocumento(subtipoDocumento);
	}

	@Override
	public SubtipoDocumentoDto getById(Long id) {

		Optional<SubtipoDocumento> subtipoDocumento = subtipoDocumentoRepository.findById(id);

		if (!subtipoDocumento.isPresent()) {
			throw new RuntimeException("El Tipo de Documento con id : " + id + " no existe");
		}

		return subtipoDocumentoMapperImpl.mapSubtipoDocumento(subtipoDocumento.get());
	}

	@Override
	public List<SubtipoDocumentoDto> list() {
		
		SubtipoDocumento subtipoDocumento = new SubtipoDocumento();
		subtipoDocumento.setActivo(true);

		List<SubtipoDocumento> listaSubtiposDocumento = subtipoDocumentoRepository.findAll(Example.of(subtipoDocumento));

		return subtipoDocumentoMapperImpl.mapListaSubtiposDocumento(listaSubtiposDocumento);
	}
	
	@Override
	public List<SubtipoDocumentoDto> listAll() {

		List<SubtipoDocumento> listaSubtiposDocumento = subtipoDocumentoRepository.findAll();

		return subtipoDocumentoMapperImpl.mapListaSubtiposDocumento(listaSubtiposDocumento);
	}

	@Override
	public List<SubtipoDocumentoDto> getByTipoDocumento(Long idTipoDocumento) {

		if (StringUtils.isEmpty(idTipoDocumento)) {
			throw new RuntimeException("No se obtuvo el id del tipo de documento para poder obtener sus subtipos");
		}

		Optional<TipoDocumento> tipoDocumentoConsulta = tipoDocumentoRepository.findById(idTipoDocumento);

		if (!tipoDocumentoConsulta.isPresent()) {
			throw new RuntimeException("No se obtuvo la consulta del tipo de documento.");
		}

		List<SubtipoDocumento> listaSubtiposDocumento = subtipoDocumentoRepository
				.findByTipoDocumentoAndActivo(tipoDocumentoConsulta.get(), true);

		return subtipoDocumentoMapperImpl.mapListaSubtiposDocumento(listaSubtiposDocumento);
	}

	@Transactional
	public SubtipoDocumento convertEntity(SubtipoDocumentoDto subtipoDocumentoDto) {
		Optional<CatalogoColores> color = null;
		Optional<CatalogoImagenes> logotipo = null;

		Optional<TipoDocumento> tipoDocumento = tipoDocumentoRepository
				.findById(subtipoDocumentoDto.getTipoDocumento().getId());
		
		if (!tipoDocumento.isPresent()) {
			throw new RuntimeException("No se encontró el Tipo de Documento: " + subtipoDocumentoDto.getDescripcion());
		}
		
		if (subtipoDocumentoDto.getImagen() != null && subtipoDocumentoDto.getImagen().getId() != null) {
			
			 logotipo = catalogoImagenesRepository.findById(subtipoDocumentoDto.getImagen().getId());
			 
			 if (logotipo == null) {
					throw new RuntimeException("No se encontró el id del logotipo  => " + subtipoDocumentoDto.getImagen().getId());
				}
			 
		}
		
		if (subtipoDocumentoDto.getColor() != null && subtipoDocumentoDto.getColor().getId() != null) {
			
			color = catalogoColoresRepository.findById(subtipoDocumentoDto.getColor().getId());
			
			if (color == null) {
				throw new RuntimeException("No se encontró el id del color  => " + subtipoDocumentoDto.getColor().getId());
			}
			
		}

		return subtipoDocumentoMapperImpl.populateSubtipoDocumento(subtipoDocumentoDto, tipoDocumento.get(), color != null ? color.get() : null, logotipo !=null ? logotipo.get(): null);
	}
	
	@Override
	@Transactional
	public SubtipoDocumentoDto eliminarImagen(Long id) {
		
		SubtipoDocumentoDto subtipoDocumentoDto = this.getById(id);
		subtipoDocumentoDto.setImagen(null);
		
		return this.actualizar(id, subtipoDocumentoDto);
	}

}
