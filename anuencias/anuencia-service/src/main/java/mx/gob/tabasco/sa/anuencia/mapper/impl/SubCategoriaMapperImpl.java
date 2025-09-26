package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentosMapDto;
import mx.gob.tabasco.sa.anuencia.data.dto.SubCategoriaDocumentoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.SubCategoriaDocumentoRequeridoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.SubCategoriaDto;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaLote;
import mx.gob.tabasco.sa.anuencia.data.model.CatProveedores;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoColores;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoSubCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoUnidadMedida;
import mx.gob.tabasco.sa.anuencia.data.model.Documento;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumentoRequerido;
import mx.gob.tabasco.sa.anuencia.mapper.SubCategoriaMapper;

@Component
public class SubCategoriaMapperImpl implements SubCategoriaMapper {

	@Autowired
	CatProveedoresMapperImpl catProveedorMapper = new CatProveedoresMapperImpl();

	@Autowired
	UnidadMedidaMapperImpl unidadMedidaMapper = new UnidadMedidaMapperImpl();
	
	@Autowired
	CatalogoColoresMapperImpl catalogoColoresMapper = new CatalogoColoresMapperImpl();
	
	@Autowired
	CatalogoImagenesMapperImpl catalogoImagenesMapper = new CatalogoImagenesMapperImpl();
	

	@Override
	public List<SubCategoriaDto> mapSubCategorias(Collection<CatalogoSubCategorias> listaSubCategorias) {
		// TODO Auto-generated method stub
		List<SubCategoriaDto> subCategorias = new ArrayList<>();

		if (!listaSubCategorias.isEmpty()) {
			subCategorias.addAll(listaSubCategorias.stream().map(subCategoria -> {
				return this.mapSubCategoria(subCategoria, null);
			}).collect(Collectors.toList()));
		}

		return subCategorias;
	}

	@Override
	public SubCategoriaDto mapSubCategoria(CatalogoSubCategorias subCategoria,
			List<AnuenciaDocumentosMapDto> anuenciaDocumentosMapDtos) {
		// TODO Auto-generated method stub
		SubCategoriaDto subCategoriaDto = new SubCategoriaDto();
		Set<SubCategoriaDocumentoRequerido> docuementosRequeridosActivos = new HashSet<>();

		BeanUtils.copyProperties(subCategoria, subCategoriaDto);

		if (subCategoria.getDocumentosRequeridos() != null && !subCategoria.getDocumentosRequeridos().isEmpty()) {
			
			subCategoria.getDocumentosRequeridos().forEach(docRequ ->{
				if(docRequ.getActivo()) {
					docuementosRequeridosActivos.add(docRequ);
				}
			});
			
			subCategoriaDto.setDocumentosRequeridos(this.mapSubCategoriaDocumentosRequeridos(
					docuementosRequeridosActivos, anuenciaDocumentosMapDtos));
		}

		if (subCategoria.getUnidaMedida() != null) {
			subCategoriaDto.setUnidadMedida(unidadMedidaMapper.mapUnidadMedida(subCategoria.getUnidaMedida()));
		}
		
		if (subCategoria.getColor() != null) {
			subCategoriaDto.setColor(catalogoColoresMapper.mapCatalogoColores(subCategoria.getColor()));
		}
		
		if (subCategoria.getImagen() != null) {
			subCategoriaDto.setImagen(catalogoImagenesMapper.mapCatalogoImagenes(subCategoria.getImagen()));
		}

		if (subCategoria.getCategoria() != null) {

			subCategoriaDto.setIdCategoria(subCategoria.getCategoria().getId());
			subCategoriaDto.setCategoria(subCategoria.getCategoria().getDescripcion());
		}
		return subCategoriaDto;
	}

	@Override
	public List<SubCategoriaDocumentoRequeridoDto> mapSubCategoriaDocumentosRequeridos(
			Collection<SubCategoriaDocumentoRequerido> documentosRequeridos,
			List<AnuenciaDocumentosMapDto> anuenciaDocumentosMapDtos) {
		// TODO Auto-generated method stub

		if (anuenciaDocumentosMapDtos != null && !anuenciaDocumentosMapDtos.isEmpty()
				&& anuenciaDocumentosMapDtos.size() > 0) {
			List<SubCategoriaDocumentoRequeridoDto> documentoRequeridoDtos = new ArrayList<>();

			anuenciaDocumentosMapDtos.forEach(subCategoriaDocumentoDto -> {
				documentoRequeridoDtos.add(this.mapDocumentoRequerido(null, subCategoriaDocumentoDto));
			});

			return documentoRequeridoDtos;
		} else {
			List<SubCategoriaDocumentoRequeridoDto> documentoRequeridoDtos = new ArrayList<>();

			documentoRequeridoDtos.addAll(documentosRequeridos.stream().map(documento -> {

				return this.mapDocumentoRequerido(documento, null);
			}).collect(Collectors.toList()));

			return documentoRequeridoDtos;
		}

	}

	@Override
	public SubCategoriaDocumentoRequeridoDto mapDocumentoRequerido(SubCategoriaDocumentoRequerido documento,
			AnuenciaDocumentosMapDto anuenciaDocumentosMapDto) {
		// TODO Auto-generated method stub
		SubCategoriaDocumentoRequeridoDto documentoRequeridoDto = new SubCategoriaDocumentoRequeridoDto();
		List<SubCategoriaDocumentoDto> listSubCatDocumento = new ArrayList<SubCategoriaDocumentoDto>();

		if (anuenciaDocumentosMapDto != null) {

			if (anuenciaDocumentosMapDto.getSubCategoriaDocumentos() != null
					&& anuenciaDocumentosMapDto.getSubCategoriaDocumentos().size() > 0) {
				anuenciaDocumentosMapDto.getSubCategoriaDocumentos().forEach(subCatDocumento -> {

					SubCategoriaDocumentoDto subCategoriaDocumentoDto = new SubCategoriaDocumentoDto();
					subCategoriaDocumentoDto.setDescripcion(subCatDocumento.getDescripcion());
					subCategoriaDocumentoDto.setId(subCatDocumento.getId());
					subCategoriaDocumentoDto.setIdAnuenciaLote(subCatDocumento.getAnuenciaLote().getId());
					subCategoriaDocumentoDto
							.setIdDocumentoRequerido(subCatDocumento.getSubCategoriaDocumentoRequerido().getId());
					subCategoriaDocumentoDto.setNombre(subCatDocumento.getNombre());
					subCategoriaDocumentoDto.setRuta(subCatDocumento.getRuta());
					subCategoriaDocumentoDto.setHashDocumento(subCatDocumento.getHashDocumento());
					subCategoriaDocumentoDto.setFecha(subCatDocumento.getFecha());
					subCategoriaDocumentoDto.setNumeroCertificado(subCatDocumento.getNumeroCertificado());
					subCategoriaDocumentoDto.setSelloDigital(subCatDocumento.getSelloDigital());
					subCategoriaDocumentoDto.setNumeroCertificadoOficio(subCatDocumento.getNumeroCertificadoOficio());
					subCategoriaDocumentoDto.setSelloDigitalOficio(subCatDocumento.getSelloDigitalOficio());
					subCategoriaDocumentoDto.setRequiereProveedor(
							subCatDocumento.getSubCategoriaDocumentoRequerido().getDocumento().getRequiereProveedor());

					if (subCatDocumento.getProveedor() != null) {
						subCategoriaDocumentoDto
								.setProveedor(catProveedorMapper.mapProveedor(subCatDocumento.getProveedor()));
					}

					listSubCatDocumento.add(subCategoriaDocumentoDto);
				});

			}

			BeanUtils.copyProperties(anuenciaDocumentosMapDto.getSubCategoriaDocumentoRequerido(),
					documentoRequeridoDto);

			documentoRequeridoDto.setCodigoDocumento(
					anuenciaDocumentosMapDto.getSubCategoriaDocumentoRequerido().getDocumento().getCodigo());
			documentoRequeridoDto.setDescripcionDocumento(
					anuenciaDocumentosMapDto.getSubCategoriaDocumentoRequerido().getDocumento().getDescripcion());
			documentoRequeridoDto.setRequiereProveedor(
					anuenciaDocumentosMapDto.getSubCategoriaDocumentoRequerido().getDocumento().getRequiereProveedor());
			documentoRequeridoDto.setSubCategoriaDocumentoDtos(listSubCatDocumento);

			return documentoRequeridoDto;
		} else {
			BeanUtils.copyProperties(documento, documentoRequeridoDto);
			documentoRequeridoDto.setCodigoDocumento(documento.getDocumento().getCodigo());
			documentoRequeridoDto.setDescripcionDocumento(documento.getDocumento().getDescripcion());
			documentoRequeridoDto.setRequiereProveedor(documento.getDocumento().getRequiereProveedor());

			return documentoRequeridoDto;
		}
	}

	@Override
	public SubCategoriaDocumento populateSubCategoriaDocumento(SubCategoriaDocumentoDto subCategoriaDocumentoDto,
			AnuenciaLote anuenciaLote, SubCategoriaDocumentoRequerido subCategoriaDocumentoRequerido,
			CatProveedores proveedor) {
		SubCategoriaDocumento subCategoriaDocumento = new SubCategoriaDocumento();

		BeanUtils.copyProperties(subCategoriaDocumentoDto, subCategoriaDocumento);

		subCategoriaDocumento.setAnuenciaLote(anuenciaLote);
		subCategoriaDocumento.setSubCategoriaDocumentoRequerido(subCategoriaDocumentoRequerido);
		subCategoriaDocumento.setProveedor(proveedor != null ? proveedor : null);

		return subCategoriaDocumento;
	}

	@Override
	public SubCategoriaDocumentoDto mapSubCategoriaDocumento(SubCategoriaDocumento subCategoriaDocumento) {

		SubCategoriaDocumentoDto subCategoriaDocumentoDto = new SubCategoriaDocumentoDto();

		BeanUtils.copyProperties(subCategoriaDocumento, subCategoriaDocumentoDto);
		subCategoriaDocumentoDto.setIdAnuenciaLote(subCategoriaDocumento.getAnuenciaLote().getId());
		subCategoriaDocumentoDto
				.setIdDocumentoRequerido(subCategoriaDocumento.getSubCategoriaDocumentoRequerido().getId());

		if (subCategoriaDocumento.getProveedor() != null) {
			subCategoriaDocumentoDto
					.setProveedor(catProveedorMapper.mapProveedor(subCategoriaDocumento.getProveedor()));
		}
		return subCategoriaDocumentoDto;
	}

	@Override
	public CatalogoSubCategorias populateCatalogoSubCateogoria(SubCategoriaDto subCategoria,
			CatalogoCategorias categoria, CatalogoImagenes imagen, CatalogoUnidadMedida unidadMedida, CatalogoColores color) {

		CatalogoSubCategorias subCategoriaObj = new CatalogoSubCategorias();

		BeanUtils.copyProperties(subCategoria, subCategoriaObj);
		subCategoriaObj.setCategoria(categoria != null ? categoria : null);
		subCategoriaObj.setImagen(imagen != null ? imagen : null);
		subCategoriaObj.setUnidaMedida(unidadMedida != null ? unidadMedida : null);
		subCategoriaObj.setColor(color != null ? color : null);

		return subCategoriaObj;
	}

	@Override
	public SubCategoriaDocumentoRequerido populateSubCategoriaDocumentoRequerido(
			SubCategoriaDocumentoRequeridoDto subCategoriaDocumentoDto, CatalogoSubCategorias catalogoSubCategorias,
			Documento documento) {
		SubCategoriaDocumentoRequerido subCategoriaDocumentoRequerido = new SubCategoriaDocumentoRequerido();

		BeanUtils.copyProperties(subCategoriaDocumentoDto, subCategoriaDocumentoRequerido);

		subCategoriaDocumentoRequerido.setDocumento(documento);
		subCategoriaDocumentoRequerido.setSubCategoria(catalogoSubCategorias);

		return subCategoriaDocumentoRequerido;
	}

	@Override
	public SubCategoriaDocumentoRequeridoDto mapSubCategoriaDocumentoRequerido(
			SubCategoriaDocumentoRequerido documento) {
		// TODO Auto-generated method stub
		SubCategoriaDocumentoRequeridoDto documentoRequeridoDto = new SubCategoriaDocumentoRequeridoDto();

		BeanUtils.copyProperties(documento, documentoRequeridoDto);

		documentoRequeridoDto.setCodigoDocumento(documento.getDocumento().getCodigo());
		documentoRequeridoDto.setDescripcionDocumento(documento.getDocumento().getDescripcion());
		documentoRequeridoDto.setRequiereProveedor(documento.getDocumento().getRequiereProveedor());
		documentoRequeridoDto.setIdDocumento(documento.getDocumento().getId());
		
		SubCategoriaDto subCategoriaDto = this.mapSubCategoria(documento.getSubCategoria(),null);
		documentoRequeridoDto.setSubCategoria(subCategoriaDto);
		
		return documentoRequeridoDto;

	}

	@Override
	public List<SubCategoriaDocumentoRequeridoDto> mapSubCategoriasDocumentosRequeridos(
			Collection<SubCategoriaDocumentoRequerido> documentosRequeridos) {
		// TODO Auto-generated method stub

		List<SubCategoriaDocumentoRequeridoDto> documentoRequeridoDtos = new ArrayList<>();

		if (!CollectionUtils.isEmpty(documentosRequeridos)) {
			documentoRequeridoDtos.addAll(documentosRequeridos.stream().map(documento -> {

				return this.mapSubCategoriaDocumentoRequerido(documento);
			}).collect(Collectors.toList()));

		}

		return documentoRequeridoDtos;
	}
}
