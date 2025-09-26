package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentorequeridoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentosMapDto;
import mx.gob.tabasco.sa.anuencia.data.dto.TipoAnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumentoRequerido;
import mx.gob.tabasco.sa.anuencia.data.model.CatProveedores;
import mx.gob.tabasco.sa.anuencia.mapper.AnuenciaDocumentoMapper;

/**
 * AnuenciaDocumentoMapper
 * @author cmaig
 */
@Component
public class AnuenciaDocumentoMapperImpl implements AnuenciaDocumentoMapper{
	
	@Autowired
	CatProveedoresMapperImpl catProveedorMapper = new CatProveedoresMapperImpl();

	/**
	 * Metodo que mapea de una entidad Dto.
	 * @param AnuenciaDocumento-Entidad para convert a aun Dto
	 * @return AnuenciaDocumentoDto-Entidad convertida en Dto de tranferencia de datos.
	 */
	@Override
	public AnuenciaDocumentoDto mapAnuenciaDocumento(AnuenciaDocumento anuenciaDocumento) {
		
		AnuenciaDocumentoDto dtoAnuenciaDoc = new AnuenciaDocumentoDto();
		
		BeanUtils.copyProperties(anuenciaDocumento, dtoAnuenciaDoc);
		dtoAnuenciaDoc.setIdAnuencia(anuenciaDocumento.getAnuencia().getId());
		dtoAnuenciaDoc.setIdDocRequerido(anuenciaDocumento.getDocumentoRequerido().getId());
		dtoAnuenciaDoc.setDescTipoDocumento(anuenciaDocumento.getDocumentoRequerido().getDocumento().getDescripcion());

		dtoAnuenciaDoc.setRequiereProveedor(anuenciaDocumento.getDocumentoRequerido().getDocumento().getRequiereProveedor());
		
		if(anuenciaDocumento.getProveedor() != null) {
			dtoAnuenciaDoc.setProveedor(catProveedorMapper.mapProveedor(anuenciaDocumento.getProveedor()));
		}

		return dtoAnuenciaDoc;
	}
	
	@Override
	public AnuenciaDocumentorequeridoDto mapAnuenciaDocRequerido(AnuenciaDocumentoRequerido anuenciaDocumentoRequerido,
																 List<AnuenciaDocumento> anuenciaDocumentos) {
		
		AnuenciaDocumentorequeridoDto anuenciaDocumentorequeridoDto = new AnuenciaDocumentorequeridoDto();
		List<AnuenciaDocumentoDto> listAnuenciaDocumento = new ArrayList<AnuenciaDocumentoDto>();
		
		TipoAnuenciaDto tipoAnuenciaDto = new TipoAnuenciaDto();
		tipoAnuenciaDto.setId(anuenciaDocumentoRequerido.getTipoAnuencia().getId());
		tipoAnuenciaDto.setCodigo(anuenciaDocumentoRequerido.getTipoAnuencia().getCodigo());
		tipoAnuenciaDto.setFormatoSalida(anuenciaDocumentoRequerido.getTipoAnuencia().getFormatoSalida());
		
		if(anuenciaDocumentos != null && anuenciaDocumentos.size() > 0) {
			anuenciaDocumentos.forEach(anuenciaDocumento ->{
				AnuenciaDocumentoDto anuenciaDocumentoDto = this.mapAnuenciaDocumento(anuenciaDocumento);
				
				listAnuenciaDocumento.add(anuenciaDocumentoDto);
				
			});
		}
		
		BeanUtils.copyProperties(anuenciaDocumentoRequerido, anuenciaDocumentorequeridoDto);
		anuenciaDocumentorequeridoDto.setTipoAnuenciaDto(tipoAnuenciaDto);
		anuenciaDocumentorequeridoDto.setCodigo(anuenciaDocumentoRequerido.getDocumento().getCodigo());
		anuenciaDocumentorequeridoDto.setDescripcion(anuenciaDocumentoRequerido.getDocumento().getDescripcion());
		anuenciaDocumentorequeridoDto.setRequiereProveedor(anuenciaDocumentoRequerido.getDocumento().getRequiereProveedor());
		anuenciaDocumentorequeridoDto.setAnuenciaDocumentoDtos(listAnuenciaDocumento);
		
		return anuenciaDocumentorequeridoDto;
		
	}

	@Override
	public List<AnuenciaDocumentoDto> mapAnuenciaDocumentos(Collection<AnuenciaDocumento> listaAnuenciaDocumento) {
		
		List<AnuenciaDocumentoDto> anuenciaDocumentoDtoLista = new ArrayList<AnuenciaDocumentoDto>();
		

		listaAnuenciaDocumento.forEach(anuenciaDoc ->{
			anuenciaDocumentoDtoLista.add(this.mapAnuenciaDocumento(anuenciaDoc));
		});
		
		return anuenciaDocumentoDtoLista;
	}
	
	@Override
	public List<AnuenciaDocumentorequeridoDto> mapAnuenciaDocRequeridos(List<AnuenciaDocumentosMapDto> anuenciaDocumentosMapDtos){		
		List<AnuenciaDocumentorequeridoDto> anuenciaDocumentorequeridoDtos = new ArrayList<AnuenciaDocumentorequeridoDto>();
		
		anuenciaDocumentosMapDtos.forEach(anuenciaDocumentoMap ->{
			anuenciaDocumentorequeridoDtos.add(this.mapAnuenciaDocRequerido(anuenciaDocumentoMap.getAnuenciaDocumentoRequerido(),
																			anuenciaDocumentoMap.getAnuenciaDocumentos()));
		});
		
		return anuenciaDocumentorequeridoDtos;
		
	}
	
	@Override
	public AnuenciaDocumento populateAnuenciaDocumento(AnuenciaDocumentoDto anuenciaDocumentoDto, Anuencia anuencia, AnuenciaDocumentoRequerido anuenciaDocumentoRequerido, CatProveedores proveedor) {
		AnuenciaDocumento anuenciaDocumento = new AnuenciaDocumento();
		
		BeanUtils.copyProperties(anuenciaDocumentoDto, anuenciaDocumento);
		
		anuenciaDocumento.setAnuencia(anuencia);
		anuenciaDocumento.setDocumentoRequerido(anuenciaDocumentoRequerido);
		anuenciaDocumento.setProveedor(proveedor != null ? proveedor : null);
		
		return anuenciaDocumento;
	}

}
