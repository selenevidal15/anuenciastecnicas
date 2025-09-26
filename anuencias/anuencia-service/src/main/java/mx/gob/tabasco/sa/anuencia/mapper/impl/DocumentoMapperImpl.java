package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.DocumentoDto;
import mx.gob.tabasco.sa.anuencia.data.model.Documento;
import mx.gob.tabasco.sa.anuencia.data.model.SubtipoDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.TipoDocumento;
import mx.gob.tabasco.sa.anuencia.mapper.DocumentoMapper;

@Component
public class DocumentoMapperImpl implements DocumentoMapper {

	@Autowired
	TipoDocumentoMapperImpl tipoDocumentoMapperImpl = new TipoDocumentoMapperImpl();

	@Autowired
	SubtipoDocumentoMapperImpl subtipoDocumentoMapperImpl = new SubtipoDocumentoMapperImpl();

	@Override
	public DocumentoDto mapDocumento(Documento documento) {

		DocumentoDto documentoDto = new DocumentoDto();

		BeanUtils.copyProperties(documento, documentoDto);

		if (documento.getTipo() != null) {
			documentoDto.setTipo(tipoDocumentoMapperImpl.mapTipoDocumento(documento.getTipo()));
		}

		if (documento.getSubtipoDocumento() != null) {
			documentoDto.setSubtipoDocumento(
					subtipoDocumentoMapperImpl.mapSubtipoDocumento(documento.getSubtipoDocumento()));
		}

		return documentoDto;
	}

	@Override
	public Documento populateDocumento(DocumentoDto documentoDto, TipoDocumento tipoDocumento,
			SubtipoDocumento subtipoDocumento) {

		Documento documento = new Documento();

		BeanUtils.copyProperties(documentoDto, documento);

		documento.setTipo(tipoDocumento);
		documento.setSubtipoDocumento(subtipoDocumento);

		return documento;
	}

	@Override
	public List<DocumentoDto> mapListaDocumentos(List<Documento> listaDocumentos) {

		List<DocumentoDto> listaDocumentoDto = new ArrayList<DocumentoDto>();

		listaDocumentoDto.addAll(listaDocumentos.stream().map(documento -> {
			return this.mapDocumento(documento);
		}).collect(Collectors.toList()));

		return listaDocumentoDto;
	}

}
