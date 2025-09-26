package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.SubCategoriaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoColores;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoSubCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoUnidadMedida;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoCategoriaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoColoresRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoImagenesRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoSubCategoriaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoUnidadMedidaRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.SubCategoriaMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.CatalogoSubCategoriaService;

@Service("catalogoSubCategoriaServiceImpl")
@Transactional(readOnly = true)
public class CatalogoSubCategoriaServiceImpl implements CatalogoSubCategoriaService {

	@Autowired
	private CatalogoSubCategoriaRepository catalogoSubCategoriaRepository;

	@Autowired
	private CatalogoImagenesRepository catalogoImagenesRepository;

	@Autowired
	CatalogoCategoriaRepository catalogoCategoriaRepository;

	@Autowired
	private CatalogoUnidadMedidaRepository catalogoUnidadMedidaRepository;
	
	@Autowired
	private CatalogoColoresRepository catalogoColoresRepository;

	private SubCategoriaMapperImpl subCategoriaMapperImpl = new SubCategoriaMapperImpl();

	@Override
	@Transactional
	public SubCategoriaDto guardar(SubCategoriaDto subCategoria) {
		subCategoria.setActivo(Boolean.TRUE);
		CatalogoSubCategorias saveObj = this.catalogoSubCategoriaRepository.save(this.convertEntity(subCategoria));

		return this.subCategoriaMapperImpl.mapSubCategoria(saveObj, null);
	}

	@Override
	@Transactional
	public SubCategoriaDto actualizar(SubCategoriaDto subCategoria, Long id) {

		Optional<CatalogoSubCategorias> consultaSubCat = this.catalogoSubCategoriaRepository.findById(id);

		if (!consultaSubCat.isPresent()) {
			throw new RuntimeException("No se encontró la subcategoria con el id: " + id);
		}

		CatalogoSubCategorias saveObj = this.catalogoSubCategoriaRepository.save(this.convertEntity(subCategoria));

		return this.subCategoriaMapperImpl.mapSubCategoria(saveObj, null);
	}

	@Override
	public SubCategoriaDto eliminar(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public SubCategoriaDto getById(Long id) {
		Optional<CatalogoSubCategorias> consultaSubCat = this.catalogoSubCategoriaRepository.findById(id);

		if (!consultaSubCat.isPresent()) {
			throw new RuntimeException("No se encontró la subcategoria con el id: " + id);
		}

		return this.subCategoriaMapperImpl.mapSubCategoria(consultaSubCat.get(), null);
	}

	@Override
	public List<SubCategoriaDto> listByCategoria(Long idCategoria) {
		Optional<CatalogoCategorias> categoria = this.catalogoCategoriaRepository.findById(idCategoria);

		if (!categoria.isPresent()) {
			throw new RuntimeException("No se encontro la cateogira con el id: " + idCategoria);
		}

		List<CatalogoSubCategorias> listaSubCategoria = this.catalogoSubCategoriaRepository
				.findByCategoria(categoria.get());

		return this.subCategoriaMapperImpl.mapSubCategorias(listaSubCategoria);
	}

	@Transactional
	private CatalogoSubCategorias convertEntity(SubCategoriaDto subCategoria) {

		Optional<CatalogoCategorias> categoria = null;
		Optional<CatalogoImagenes> imagen = null;
		Optional<CatalogoUnidadMedida> unidadMedida = null;
		Optional<CatalogoColores> color = null;

		if (subCategoria.getIdCategoria() != null) {
			categoria = this.catalogoCategoriaRepository.findById(subCategoria.getIdCategoria());

			if (!categoria.isPresent()) {
				throw new RuntimeException("No se encontró la categoria con el id: " + subCategoria.getIdCategoria());
			}
		}

		if (subCategoria.getImagen() != null && subCategoria.getImagen().getId() != null) {
			imagen = this.catalogoImagenesRepository.findById(subCategoria.getImagen().getId());

			if (!imagen.isPresent()) {
				throw new RuntimeException("No se encontró el la imagen con el id: " + subCategoria.getImagen().getId());
			}
		}

		if (subCategoria.getUnidadMedida() != null && subCategoria.getUnidadMedida().getId() != null) {
			unidadMedida = this.catalogoUnidadMedidaRepository.findById(subCategoria.getUnidadMedida().getId());
		}
		
		if (subCategoria.getColor() != null && subCategoria.getColor().getId() != null) {
			color = this.catalogoColoresRepository.findById(subCategoria.getColor().getId());
		}

		return this.subCategoriaMapperImpl.populateCatalogoSubCateogoria(subCategoria,
				categoria != null ? categoria.get() : null, imagen != null ? imagen.get() : null,
				unidadMedida != null ? unidadMedida.get() : null, color != null ? color.get() : null);
	}

	@Override
	public List<SubCategoriaDto> listByActivo() {

		List<CatalogoSubCategorias> listaSubCategoria = this.catalogoSubCategoriaRepository.findByActivo(true);

		return this.subCategoriaMapperImpl.mapSubCategorias(listaSubCategoria);
	}
	
	@Override
	@Transactional
	public SubCategoriaDto eliminarImagen(Long id) {
		
		SubCategoriaDto subCategoriaDto = this.getById(id);
		subCategoriaDto.setImagen(null);
		
		return this.actualizar(subCategoriaDto, id);
	}
}
