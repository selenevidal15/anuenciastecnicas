package mx.gob.tabasco.sa.anuencia.service;

import java.util.Date;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentorequeridoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumento;

public interface AnuenciaDocumentoService {
	
	AnuenciaDocumentoDto guardarAnuenciaDocumento(AnuenciaDocumentoDto anuenciaDocumentoDto, AnuenciaObservacionDto observacion, String usuario) throws Exception;
	
	void eliminarAnuenciaDocumento(Long idAnuenciaDocumento);

	AnuenciaDocumentoDto getAnuenciasDocumento(Long idAnuencia);
	
	List<AnuenciaDocumentoDto> getAnuenciasDocumentos(Long idAnuencia);
	
	AnuenciaDocumento getAnuenciaDocumentoById(Long idAnuenciaDocumento);
	
	AnuenciaDocumento getAnuenciaDocumento(Long idAnuencia, Long idDocumentoRequerido);
	
	List<AnuenciaDocumentorequeridoDto> getAnuenciasDocumentosRequeridos(Long idAnuencia, String tipo);

	AnuenciaDocumentoDto getById(Long idAnuenciaDocumento);

	ResponseEntity<?> guardarArchivo(MultipartFile archivo, Long id_anuencia, Long id_docRequerido, Long id_documento,
			String anuenciaObservacionDto, Long proveedor, String nombreDocumento, Date fechaDocumento, String usuario,
			String numeroCertificado, String selloDigital, String numeroCertificadoOficio, String selloDigitalOficio)
			throws Exception;
	
	AnuenciaDocumentoDto actualizaHashDocumento(Long id_documento, AnuenciaDocumentoDto documentoDto);
}
