package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentorequeridoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.TipoAnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumentoRequerido;
import mx.gob.tabasco.sa.anuencia.data.model.Documento;
import mx.gob.tabasco.sa.anuencia.data.model.TipoAnuencia;
import mx.gob.tabasco.sa.anuencia.mapper.DocumentoRequeridoMapper;

@Component
public class DocumentoRequeridoMapperImpl implements DocumentoRequeridoMapper {

	@Override
	public AnuenciaDocumentorequeridoDto mapDocumentoRequerido(AnuenciaDocumentoRequerido documento) {
		// TODO Auto-generated method stub
		AnuenciaDocumentorequeridoDto documentoRequeridoDto = new AnuenciaDocumentorequeridoDto();

		BeanUtils.copyProperties(documento, documentoRequeridoDto);

		documentoRequeridoDto.setDescripcion(documento.getDocumento().getDescripcion());

		TipoAnuenciaDto tipoAnuencia = new TipoAnuenciaDto();
		BeanUtils.copyProperties(documento.getTipoAnuencia(), tipoAnuencia);
		documentoRequeridoDto.setTipoAnuenciaDto(tipoAnuencia);
		documentoRequeridoDto.setIdDocumento(documento.getDocumento().getId());
		documentoRequeridoDto.setOpcional(documento.getOpcional());
		documentoRequeridoDto.setActivo(documento.getActivo());
		documentoRequeridoDto.setTipoDocumento(documento.getDocumento().getTipo().getDescripcion());
		
		return documentoRequeridoDto;
	}

	@Override
	public AnuenciaDocumentoRequerido populateDocumentoRequerido(AnuenciaDocumentorequeridoDto docRequerdo,
			Documento documento, TipoAnuencia tipoAnuencia) {
		// TODO Auto-generated method stub
		AnuenciaDocumentoRequerido docRequerido = new AnuenciaDocumentoRequerido();
		BeanUtils.copyProperties(docRequerdo, docRequerido);

		docRequerido.setDocumento(documento);
		docRequerido.setTipoAnuencia(tipoAnuencia);
		docRequerido.setOpcional(docRequerdo.getOpcional());
		
		return docRequerido;
	}

	@Override
	public List<AnuenciaDocumentorequeridoDto> mapListaDocumentosRequeridos(
			List<AnuenciaDocumentoRequerido> listaDocumentosRequeridos) {
		// TODO Auto-generated method stub
		List<AnuenciaDocumentorequeridoDto> listaDocumentoRequeridosReturn = new ArrayList<>();

		if (!CollectionUtils.isEmpty(listaDocumentosRequeridos)) {
			listaDocumentoRequeridosReturn.addAll(listaDocumentosRequeridos.stream().map(documento -> {
				return this.mapDocumentoRequerido(documento);
			}).collect(Collectors.toList()));
		}

		return listaDocumentoRequeridosReturn;
	}

}
