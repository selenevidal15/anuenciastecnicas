package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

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

public interface SubCategoriaMapper {

	List<SubCategoriaDto> mapSubCategorias(Collection<CatalogoSubCategorias> listaSubCategorias);

	SubCategoriaDto mapSubCategoria(CatalogoSubCategorias subCategoria, List<AnuenciaDocumentosMapDto> anuenciaDocumentosMapDtos);

	List<SubCategoriaDocumentoRequeridoDto> mapSubCategoriaDocumentosRequeridos(
			Collection<SubCategoriaDocumentoRequerido> documentosRequeridos,
			List<AnuenciaDocumentosMapDto> anuenciaDocumentosMapDtos);

	SubCategoriaDocumentoRequeridoDto mapDocumentoRequerido(SubCategoriaDocumentoRequerido documento,
			AnuenciaDocumentosMapDto anuenciaDocumentosMapDto);

	SubCategoriaDocumentoDto mapSubCategoriaDocumento(SubCategoriaDocumento subCategoriaDocumento);

	SubCategoriaDocumento populateSubCategoriaDocumento(SubCategoriaDocumentoDto subCategoriaDocumentoDto,
			AnuenciaLote anuenciaLote, SubCategoriaDocumentoRequerido subCategoriaDocumentoRequerido,
			CatProveedores proveedor);

	CatalogoSubCategorias populateCatalogoSubCateogoria(SubCategoriaDto subCategoria, CatalogoCategorias categoria,CatalogoImagenes imagen, CatalogoUnidadMedida unidadMedida, CatalogoColores color);

	SubCategoriaDocumentoRequerido populateSubCategoriaDocumentoRequerido(
			SubCategoriaDocumentoRequeridoDto subCategoriaDocumentoDto, CatalogoSubCategorias catalogoSubCategorias,
			Documento documento);

	SubCategoriaDocumentoRequeridoDto mapSubCategoriaDocumentoRequerido(SubCategoriaDocumentoRequerido documento);

	List<SubCategoriaDocumentoRequeridoDto> mapSubCategoriasDocumentosRequeridos(
			Collection<SubCategoriaDocumentoRequerido> documentosRequeridos); 
}
