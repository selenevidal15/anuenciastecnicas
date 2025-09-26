package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.SubCategoriaDocumentoRequeridoDto;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumentoRequerido;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoSubCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.Documento;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumentoRequerido;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoSubCategoriaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.DocumentoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.SubCategoriaDocumentoRequeridoRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.SubCategoriaMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.SubCategoriaDocumentoRequeridoService;

@Service("subCategoriaDocumentoRequeridoServiceImpl")
@Transactional(readOnly = true)
public class SubCategoriaDocumentoRequeridoServiceImpl implements SubCategoriaDocumentoRequeridoService {

	private SubCategoriaMapperImpl impl = new SubCategoriaMapperImpl();

	@Autowired
	SubCategoriaDocumentoRequeridoRepository subCategoriaDocumentoRequeridoRepository;

	@Autowired
	DocumentoRepository documentoRepository;

	@Autowired
	CatalogoSubCategoriaRepository catalogoSubCategoriaRepository;

	@Override
	@Transactional
	public SubCategoriaDocumentoRequeridoDto guardar(SubCategoriaDocumentoRequeridoDto docRequerido) {
		docRequerido.setActivo(Boolean.TRUE);
		
		SubCategoriaDocumentoRequerido saveObj = this.subCategoriaDocumentoRequeridoRepository
				.save(this.convertEntity(docRequerido));
		return this.impl.mapSubCategoriaDocumentoRequerido(saveObj);
	}

	@Override
	@Transactional
	public SubCategoriaDocumentoRequeridoDto actualizar(SubCategoriaDocumentoRequeridoDto docRequerido, Long id) {

		Optional<SubCategoriaDocumentoRequerido> documentoReq = subCategoriaDocumentoRequeridoRepository.findById(id);

		if (!documentoReq.isPresent()) {
			throw new RuntimeException("El Sub Documento Requerido con id: " + id + " no existe");
		}

		SubCategoriaDocumentoRequerido saveObj = this.subCategoriaDocumentoRequeridoRepository
				.save(this.convertEntity(docRequerido));

		return this.impl.mapSubCategoriaDocumentoRequerido(saveObj);
	}

	@Override
	public SubCategoriaDocumentoRequeridoDto eliminar(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public SubCategoriaDocumentoRequeridoDto getById(Long id) {
		Optional<SubCategoriaDocumentoRequerido> documentoReq = subCategoriaDocumentoRequeridoRepository.findById(id);

		if (!documentoReq.isPresent()) {
			throw new RuntimeException("El Sub Documento Requerido con id: " + id + " no existe");
		}

		return this.impl.mapSubCategoriaDocumentoRequerido(documentoReq.get());
	}

	@Override
	public List<SubCategoriaDocumentoRequeridoDto> list() {
		// TODO Auto-generated method stub
		return this.impl.mapSubCategoriasDocumentosRequeridos(this.subCategoriaDocumentoRequeridoRepository.findAll());
	}

	@Transactional
	private SubCategoriaDocumentoRequerido convertEntity(SubCategoriaDocumentoRequeridoDto documentoRequerido) {

		Optional<Documento> documento = null;
		Optional<CatalogoSubCategorias> catalogoSubCategorias = null;

		if (documentoRequerido.getIdDocumento() != null) {
			documento = this.documentoRepository.findById(documentoRequerido.getIdDocumento());

			if (!documento.isPresent()) {
				throw new RuntimeException(
						"No se encontró la categoria con el id: " + documentoRequerido.getIdDocumento());
			}
		}

		if (documentoRequerido.getSubCategoria() != null) {
			catalogoSubCategorias = this.catalogoSubCategoriaRepository
					.findById(documentoRequerido.getSubCategoria().getId());
		}

		if (documentoRequerido != null && documentoRequerido.getId() == null) {

			Optional<SubCategoriaDocumentoRequerido> validExistencia = this.subCategoriaDocumentoRequeridoRepository
					.findByDocumentoAndSubCategoriaAndActivo(documento.get(), catalogoSubCategorias.get(),true);

			if (validExistencia.isPresent()) {
				throw new RuntimeException("La relación ya existe.");
			}
		}
		
		return this.impl.populateSubCategoriaDocumentoRequerido(documentoRequerido,
				catalogoSubCategorias != null ? catalogoSubCategorias.get() : null,
				documento != null ? documento.get() : null);
	}
}
