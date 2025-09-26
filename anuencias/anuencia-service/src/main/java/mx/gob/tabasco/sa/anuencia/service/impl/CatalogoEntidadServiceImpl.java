package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoEntidadesDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoEntidades;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.data.model.TipoEntidad;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoEntidadesRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoImagenesRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.TipoEntidadRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.CatalogoEntidadMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.CatalogoEntidadService;

@Service("catalogoEntidadServiceImpl")
@Transactional(readOnly = true)
public class CatalogoEntidadServiceImpl implements CatalogoEntidadService {
	@Autowired
	CatalogoEntidadesRepository catalogoEntidadesRepository;

	@Autowired
	TipoEntidadRepository tipoEntidadRepository;

	@Autowired
	CatalogoImagenesRepository catalogoImagenesRepository;

	private CatalogoEntidadMapperImpl catEntMapImpl = new CatalogoEntidadMapperImpl();

	@Override
	@Transactional(readOnly = false)
	public CatalogoEntidadesDto guardar(CatalogoEntidadesDto catalogoEntidadesDto) {
		
		catalogoEntidadesDto.setActivo(true);		
		catalogoEntidadesDto.setLeyendaAnual(true);
		catalogoEntidadesDto.setEbsOracle("N");
		CatalogoEntidades catalogoEntidadObj = catalogoEntidadesRepository.save(this.convertEntity(catalogoEntidadesDto));
	
		return this.catEntMapImpl.mapCatalogoEntidades(catalogoEntidadObj);
	}

	@Override
	@Transactional(readOnly = false)
	public CatalogoEntidadesDto actualizar(CatalogoEntidadesDto catalogoEntidadesDto, Long id) {

		Optional<CatalogoEntidades> catalogEntidades = catalogoEntidadesRepository.findById(id);

		if (!catalogEntidades.isPresent()) {
			throw new RuntimeException("El Catalogo Entidad con id: " + id + " no existe");
		}

		CatalogoEntidades catalogEntidadesObj = catalogoEntidadesRepository.save(this.convertEntity(catalogoEntidadesDto));

		return this.catEntMapImpl.mapCatalogoEntidades(catalogEntidadesObj);
	}

	@Override
	@Transactional(readOnly = false)
	public CatalogoEntidadesDto eliminar(Long id) {

		Optional<CatalogoEntidades> catalogoE = catalogoEntidadesRepository.findById(id);

		if (!catalogoE.isPresent()) {
			throw new RuntimeException("El Catalogo Entidad con id :" + " " + id + " " + "no existe");
		}

		catalogoEntidadesRepository.delete(catalogoE.get());

		return this.catEntMapImpl.mapCatalogoEntidades(catalogoE.get());
	}

	@Override
	@Transactional(readOnly = false)
	public CatalogoEntidadesDto getById(Long id) {
		
		Optional<CatalogoEntidades> catalogoE = catalogoEntidadesRepository.findById(id);

		if (!catalogoE.isPresent()) {
			throw new RuntimeException("El Catalogo Entidad con id :" + " " + id + " " + "no existe");
		}

		return this.catEntMapImpl.mapCatalogoEntidades(catalogoE.get());
	}

	@Override
	public List<CatalogoEntidadesDto> list() {
		CatalogoEntidades catalogoEntidades = new CatalogoEntidades();
		catalogoEntidades.setActivo(true);
		
		// TODO Auto-generated method stub
		List<CatalogoEntidades> listaEntidades = catalogoEntidadesRepository.findAll(Example.of(catalogoEntidades));

		return this.catEntMapImpl.mapListaCatalogoEntidades(listaEntidades);

	}
	
	@Override
	public List<CatalogoEntidadesDto> listAll() {
		// TODO Auto-generated method stub
		List<CatalogoEntidades> listaEntidades = catalogoEntidadesRepository.findAll();

		return this.catEntMapImpl.mapListaCatalogoEntidades(listaEntidades);

	}

	@Transactional
	public CatalogoEntidades convertEntity(CatalogoEntidadesDto catalogoEntidadesDto) {

		Optional<TipoEntidad> tipoEntidad = null;
		Optional<CatalogoImagenes> catalogoImagen = null;

		if (catalogoEntidadesDto.getIdTipoEntidad() != null) {
			tipoEntidad = tipoEntidadRepository.findById(catalogoEntidadesDto.getIdTipoEntidad());

			if (!tipoEntidad.isPresent()) {
				throw new RuntimeException( "No se encontró el objeto tipo entidad con el id => " + catalogoEntidadesDto.getIdTipoEntidad());
			}

		}

		if (catalogoEntidadesDto.getLogotipo() != null) {
			catalogoImagen = catalogoImagenesRepository.findById(catalogoEntidadesDto.getLogotipo().getId());

			if (!catalogoImagen.isPresent()) {
				throw new RuntimeException("No se encontró el objeto tipo entidad con el id => " + catalogoEntidadesDto.getLogotipo());
			}
		}

		return catEntMapImpl.populateCatalogoEntidades(catalogoEntidadesDto,
				tipoEntidad != null ? tipoEntidad.get() : null, catalogoImagen != null ? catalogoImagen.get() : null);
	}

	@Override
	@Transactional
	public CatalogoEntidadesDto cambiarEstado(Long id, Boolean estado) {

		Optional<CatalogoEntidades> catalogoEntidades = catalogoEntidadesRepository.findById(id);

		if (estado) {
			catalogoEntidades.get().setActivo(Boolean.TRUE);
		} else {
			catalogoEntidades.get().setActivo(Boolean.FALSE);
		}

		catalogoEntidadesRepository.save(catalogoEntidades.get());

		return catEntMapImpl.mapCatalogoEntidades(catalogoEntidades.get());
	}
	
	@Override
	@Transactional
	public CatalogoEntidadesDto eliminarImagen(Long id) {
		
		CatalogoEntidadesDto catalogoEntidadesDto = this.getById(id);
		
		Long idcatalogoImagen = catalogoEntidadesDto.getLogotipo().getId();
		
		catalogoEntidadesDto.setLogotipo(null);
		
		CatalogoEntidadesDto catalogoEntidadesDtoUpdate = this.actualizar(catalogoEntidadesDto, id);
		
		Optional<CatalogoImagenes> catalogoImagenes= catalogoImagenesRepository.findById(idcatalogoImagen);

		if (!catalogoImagenes.isPresent()) {
			throw new RuntimeException("No se ncontro la imagen" + " " + idcatalogoImagen);
		}

		try {
			catalogoImagenesRepository.delete(catalogoImagenes.get());
		} catch (Exception e) {
			throw new RuntimeException("La imagen no se elimino correctamente.");
		}
		
		return catalogoEntidadesDtoUpdate;
	}

}
