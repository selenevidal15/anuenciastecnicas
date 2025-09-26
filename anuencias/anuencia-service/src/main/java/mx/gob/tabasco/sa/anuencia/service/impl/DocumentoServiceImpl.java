package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.DocumentoDto;
import mx.gob.tabasco.sa.anuencia.data.model.Documento;
import mx.gob.tabasco.sa.anuencia.data.model.SubtipoDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.TipoDocumento;
import mx.gob.tabasco.sa.anuencia.data.repository.DocumentoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.SubtipoDocumentoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.TipoDocumentoRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.DocumentoMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.DocumentoService;

@Service("documentoServiceImpl")
@Transactional(readOnly = true)
public class DocumentoServiceImpl implements DocumentoService {

	private DocumentoMapperImpl documentoMapperImpl = new DocumentoMapperImpl();

	@Autowired
	DocumentoRepository documentoRepository;

	@Autowired
	TipoDocumentoRepository tipoDocumentoRepository;

	@Autowired
	SubtipoDocumentoRepository subtipoDocumentoRepository;

	@Override
	@Transactional(readOnly = false)
	public DocumentoDto guardar(DocumentoDto documentoDto) {

		documentoDto.setActivo(Boolean.TRUE);
		documentoDto.setRequiereProveedor(Boolean.FALSE);
		
		Documento documentoObj = documentoRepository.save(convertEntity(documentoDto));

		return documentoMapperImpl.mapDocumento(documentoObj);
	}

	@Override
	@Transactional(readOnly = false)
	public DocumentoDto actualizar(Long id, DocumentoDto documentoDto) {

		Optional<Documento> documento = documentoRepository.findById(id);

		if (!documento.isPresent()) {
			throw new RuntimeException("El Documento con id: " + id + " no existe");
		}

		Documento documentoObj = documentoRepository.save(convertEntity(documentoDto));

		return documentoMapperImpl.mapDocumento(documentoObj);
	}

	@Override
	@Transactional(readOnly = false)
	public DocumentoDto cambiarEstado(Long id, Boolean estado) {

		Optional<Documento> documento = documentoRepository.findById(id);

		if (estado) {
			documento.get().setActivo(Boolean.TRUE);
		} else {
			documento.get().setActivo(Boolean.FALSE);
		}

		documentoRepository.save(documento.get());

		return documentoMapperImpl.mapDocumento(documento.get());
	}

	@Override
	public DocumentoDto getById(Long id) {

		Optional<Documento> documento = documentoRepository.findById(id);

		if (!documento.isPresent()) {
			throw new RuntimeException("El Documento con id: " + id + " no existe");
		}

		return documentoMapperImpl.mapDocumento(documento.get());
	}

	@Override
	public List<DocumentoDto> list() {

		List<Documento> listaDocumentos = documentoRepository.findAll();

		return documentoMapperImpl.mapListaDocumentos(listaDocumentos);
	}

	@Transactional
	public Documento convertEntity(DocumentoDto documentoDto) {

		Optional<TipoDocumento> tipoDocumento = null;
		Optional<SubtipoDocumento> subtipoDocumento = null;

		if (documentoDto.getTipo() != null) {
			tipoDocumento = tipoDocumentoRepository.findById(documentoDto.getTipo().getId());

			if (!tipoDocumento.isPresent()) {
				throw new RuntimeException("No se encontró el documento con id => " + documentoDto.getTipo().getId());
			}
		}

		if (documentoDto.getSubtipoDocumento() != null) {
			subtipoDocumento = subtipoDocumentoRepository.findById(documentoDto.getSubtipoDocumento().getId());

			if (!subtipoDocumento.isPresent()) {
				throw new RuntimeException("No se encontró el subtipo de documento con id => "
						+ documentoDto.getSubtipoDocumento().getId());
			}
		}

		return documentoMapperImpl.populateDocumento(documentoDto, tipoDocumento != null ? tipoDocumento.get() : null,
				subtipoDocumento != null ? subtipoDocumento.get() : null);
	}

	@Override
	public List<DocumentoDto> listaActivos() {

		List<Documento> listaDocumentos = documentoRepository.findByActivo(true);

		return documentoMapperImpl.mapListaDocumentos(listaDocumentos);
	}

}
