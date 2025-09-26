package mx.gob.tabasco.sa.anuencia.service;

import java.util.Date;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import mx.gob.tabasco.sa.anuencia.data.bean.LoteDocumentosAnuencia;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.dto.SubCategoriaDocumentoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.SubCategoriaDto;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumentoRequerido;

public interface SubCategoriaService {
	
	List<SubCategoriaDto> list();

	SubCategoriaDocumento getSubCategoriaDocumentoById(Long idsubCategoriaDocumento);

	SubCategoriaDocumento getSubCategoriaDocumentos(Long idLote, Long idDocumentoRequerido, String descripcion);

	SubCategoriaDocumentoDto guardarSubCategoriaDocumento(SubCategoriaDocumentoDto subCategoriaDocumentoDto,AnuenciaObservacionDto solventar,String usuario) throws Exception;

	SubCategoriaDocumentoDto actualizaHashSubCategoriaDocumento(Long id_documento, SubCategoriaDocumentoDto subCategoriaDocumentoDto);
	
	void eliminarSubCategoriaDocumento(Long idsubCategoriaDocumento);

	List<SubCategoriaDto> listByCategoria(Long idCategoria, Long idPartida);
	
	SubCategoriaDocumentoRequerido getSubCategoriaDocumentoRequeridoById(Long idSubDocRequerido);
	
	SubCategoriaDocumentoDto getByIdSubCatDocumento(Long idSubCatDocumento);

	ResponseEntity<?> subirArchivo(MultipartFile archivo, Long id_lote, Long id_docRequerido,
			Long id_SubcategoriaDocumento, String anuenciaObservacionDto, Long proveedor, String nombreDocumento,
			Date fechaDocumento, String usuario, String hashDocumento, String numeroCertificado, String selloDigital,
			String numeroCertificadoOficio, String selloDigitalOficio) throws Exception;
	
	List<LoteDocumentosAnuencia> getLoteDocumentosAnuencia(Long idAnuencia);
}
