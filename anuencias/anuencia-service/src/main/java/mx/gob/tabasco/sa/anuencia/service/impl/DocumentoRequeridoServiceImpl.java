package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentorequeridoDto;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumentoRequerido;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoSubCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.Documento;
import mx.gob.tabasco.sa.anuencia.data.model.TipoAnuencia;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaDocumentoRequeridoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.DocumentoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.TipoAnuenciaRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.DocumentoRequeridoMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.DocumentoRequeridoService;

@Service("documentoRequeridoServiceImpl")
@Transactional(readOnly = true)
public class DocumentoRequeridoServiceImpl implements DocumentoRequeridoService {
	private DocumentoRequeridoMapperImpl impl = new DocumentoRequeridoMapperImpl();

	@Autowired
	AnuenciaDocumentoRequeridoRepository anuenciaDocumentoRequeridoRepository;

	@Autowired
	DocumentoRepository documentoRepository;

	@Autowired
	TipoAnuenciaRepository tipoAnuenciaRepository;

	@Override
	@Transactional
	public AnuenciaDocumentorequeridoDto guardar(AnuenciaDocumentorequeridoDto docRequerido) {
		// TODO Auto-generated method stub
		docRequerido.setActivo(Boolean.TRUE);
		
		AnuenciaDocumentoRequerido saveObj =this.anuenciaDocumentoRequeridoRepository.save(this.convertEntity(docRequerido));
		return this.impl.mapDocumentoRequerido(saveObj);
	
	}

	@Override
	@Transactional
	public AnuenciaDocumentorequeridoDto actualizar(AnuenciaDocumentorequeridoDto docRequerido, Long id) {
		// TODO Auto-generated method stub

		Optional<AnuenciaDocumentoRequerido> documentoReq = anuenciaDocumentoRequeridoRepository.findById(id);

		if (!documentoReq.isPresent()) {
			throw new RuntimeException("El Documento Requerido con id: " + id + " no existe");
		}

		return this.impl.mapDocumentoRequerido(
				this.anuenciaDocumentoRequeridoRepository.save(this.convertEntity(docRequerido)));
	}

	@Override
	public AnuenciaDocumentorequeridoDto eliminar(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public AnuenciaDocumentorequeridoDto getById(Long id) {
		// TODO Auto-generated method stub
		Optional<AnuenciaDocumentoRequerido> documentoReq = anuenciaDocumentoRequeridoRepository.findById(id);

		if (!documentoReq.isPresent()) {
			throw new RuntimeException("El Documento Requerido con id: " + id + " no existe");
		}

		return this.impl.mapDocumentoRequerido(documentoReq.get());
	}

	@Override
	public List<AnuenciaDocumentorequeridoDto> list() {
		// TODO Auto-generated method stub
		return this.impl.mapListaDocumentosRequeridos(this.anuenciaDocumentoRequeridoRepository.findAll());
	}

	@Transactional
	private AnuenciaDocumentoRequerido convertEntity(AnuenciaDocumentorequeridoDto documentoRequerido) {

		Optional<Documento> documento = null;
		Optional<TipoAnuencia> tipoAnuencia = null;

		if (documentoRequerido.getIdDocumento() != null) {
			documento = this.documentoRepository.findById(documentoRequerido.getIdDocumento());

			if (!documento.isPresent()) {
				throw new RuntimeException(
						"No se encontró la categoria con el id: " + documentoRequerido.getIdDocumento());
			}
		}

		if (documentoRequerido.getTipoAnuenciaDto() != null) {
			tipoAnuencia = this.tipoAnuenciaRepository.findById(documentoRequerido.getTipoAnuenciaDto().getId());
		}

		if (documentoRequerido != null && documentoRequerido.getId() == null) {

			Optional<AnuenciaDocumentoRequerido> validExistencia = this.anuenciaDocumentoRequeridoRepository
					.findByDocumentoAndTipoAnuenciaAndActivo(documento.get(), tipoAnuencia.get(),true);

			if (validExistencia.isPresent()) {
				throw new RuntimeException("La relación ya existe.");
			}
		}
		
		return this.impl.populateDocumentoRequerido(documentoRequerido, documento != null ? documento.get() : null,
				tipoAnuencia != null ? tipoAnuencia.get() : null);
	}
}
