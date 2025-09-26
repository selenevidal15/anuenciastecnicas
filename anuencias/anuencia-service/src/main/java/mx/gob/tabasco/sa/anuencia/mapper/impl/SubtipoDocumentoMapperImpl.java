package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.SubtipoDocumentoDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoColores;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.data.model.SubtipoDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.TipoDocumento;
import mx.gob.tabasco.sa.anuencia.mapper.SubtipoDocumentoMapper;

@Component
public class SubtipoDocumentoMapperImpl implements SubtipoDocumentoMapper {

	@Autowired
	TipoDocumentoMapperImpl tipoDocumentoMapperImpl = new TipoDocumentoMapperImpl();
	
	@Autowired
	CatalogoColoresMapperImpl catalogoColoresMapperImpl = new CatalogoColoresMapperImpl();
	
	@Autowired
	CatalogoImagenesMapperImpl catalogoImagenesMapperImpl = new CatalogoImagenesMapperImpl();

	@Override
	public SubtipoDocumentoDto mapSubtipoDocumento(SubtipoDocumento subtipoDocumento) {

		SubtipoDocumentoDto subtipoDocumentoDto = new SubtipoDocumentoDto();

		BeanUtils.copyProperties(subtipoDocumento, subtipoDocumentoDto);

		if (subtipoDocumento.getTipoDocumento() != null) {
			subtipoDocumentoDto
					.setTipoDocumento(tipoDocumentoMapperImpl.mapTipoDocumento(subtipoDocumento.getTipoDocumento()));
		}
		
		if(subtipoDocumento.getColor() != null) {
			subtipoDocumentoDto.setColor(catalogoColoresMapperImpl.mapCatalogoColores(subtipoDocumento.getColor()));
		}
		
		if(subtipoDocumento.getImagen() != null) {
			subtipoDocumentoDto.setImagen(catalogoImagenesMapperImpl.mapCatalogoImagenes(subtipoDocumento.getImagen()));
		}

		return subtipoDocumentoDto;
	}

	@Override
	public SubtipoDocumento populateSubtipoDocumento(SubtipoDocumentoDto subtipoDocumentoDto,
			TipoDocumento tipoDocumento, CatalogoColores color, CatalogoImagenes imagen) {
		
		SubtipoDocumento subtipoDocumento = new SubtipoDocumento();
		
		BeanUtils.copyProperties(subtipoDocumentoDto, subtipoDocumento);
		
		subtipoDocumento.setTipoDocumento(tipoDocumento);
		subtipoDocumento.setColor(color);
		subtipoDocumento.setImagen(imagen);
				
		return subtipoDocumento;
	}

	@Override
	public List<SubtipoDocumentoDto> mapListaSubtiposDocumento(List<SubtipoDocumento> listaSubtiposDocumento) {
		List<SubtipoDocumentoDto> listaSubtipoDocumentoDto = new ArrayList<SubtipoDocumentoDto>();

		listaSubtipoDocumentoDto.addAll(listaSubtiposDocumento.stream().map(subtipoDocumento -> {
			return this.mapSubtipoDocumento(subtipoDocumento);
		}).collect(Collectors.toList()));

		return listaSubtipoDocumentoDto;
	}

}
