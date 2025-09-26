package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.TipoDocumentoDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoColores;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.data.model.TipoDocumento;
import mx.gob.tabasco.sa.anuencia.mapper.TipoDocumentoMapper;

@Component
public class TipoDocumentoMapperImpl implements TipoDocumentoMapper {
	
	@Autowired
	CatalogoColoresMapperImpl catalogoColoresMapperImpl = new CatalogoColoresMapperImpl();
	
	@Autowired
	CatalogoImagenesMapperImpl catalogoImagenesMapperImpl = new CatalogoImagenesMapperImpl();

	@Override
	public TipoDocumentoDto mapTipoDocumento(TipoDocumento tipoDocumento) {

		TipoDocumentoDto tipoDocumentoDto = new TipoDocumentoDto();

		BeanUtils.copyProperties(tipoDocumento, tipoDocumentoDto);
		
		if(tipoDocumento.getColor() != null) {
			tipoDocumentoDto.setColor(catalogoColoresMapperImpl.mapCatalogoColores(tipoDocumento.getColor()));
		}
		
		if(tipoDocumento.getImagen() != null) {
			tipoDocumentoDto.setImagen(catalogoImagenesMapperImpl.mapCatalogoImagenes(tipoDocumento.getImagen()));
		}

		return tipoDocumentoDto;
	}

	@Override
	public TipoDocumento populateTipoDocumento(TipoDocumentoDto tipoDocumentoDto, CatalogoColores color, CatalogoImagenes imagen) {

		TipoDocumento tipoDocumento = new TipoDocumento();

		BeanUtils.copyProperties(tipoDocumentoDto, tipoDocumento);
		
		tipoDocumento.setColor(color);
		tipoDocumento.setImagen(imagen);

		return tipoDocumento;
	}

	@Override
	public List<TipoDocumentoDto> mapListaTiposDocumento(List<TipoDocumento> listaTiposDocumento) {

		List<TipoDocumentoDto> listaTipoDocumentoDto = new ArrayList<TipoDocumentoDto>();

		listaTipoDocumentoDto.addAll(listaTiposDocumento.stream().map(tipoDocumento -> {
			return this.mapTipoDocumento(tipoDocumento);
		}).collect(Collectors.toList()));

		return listaTipoDocumentoDto;
	}
}
