package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoAreaAdministrativaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoAreaAdministrativa;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoEntidades;
import mx.gob.tabasco.sa.anuencia.data.model.Municipio;
import mx.gob.tabasco.sa.anuencia.data.repository.CatAreaAdminRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoEntidadesRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.MunicipioRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.CatalogoAreaAdministrativaMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.CatalogoAreaAdministrativaService;

@Service("catalogoAreaAdministrativaServiceImpl")
@Transactional(readOnly = true)
public class CatalogoAreaAdministrativaServiceImpl implements CatalogoAreaAdministrativaService {

	private CatalogoAreaAdministrativaMapperImpl catalogoAreaAdministrativaMapperImpl = new CatalogoAreaAdministrativaMapperImpl();

	@Autowired
	private CatAreaAdminRepository catAreaAdminRepository;

	@Autowired
	private CatalogoEntidadesRepository catalogoEntidadesRepository;

	@Autowired
	private MunicipioRepository municipioRepository;

	@Override
	public CatalogoAreaAdministrativaDto getById(Long id) {

		Optional<CatalogoAreaAdministrativa> areaAdministrativa = catAreaAdminRepository.findById(id);

		if (!areaAdministrativa.isPresent()) {
			throw new RuntimeException("El área administrativa con id: " + id + " no existe.");
		}

		return this.catalogoAreaAdministrativaMapperImpl.mapCatalogoAreaAdministrativa(areaAdministrativa.get());
	}

	@Override
	@Transactional(readOnly = false)
	public CatalogoAreaAdministrativaDto guardar(CatalogoAreaAdministrativaDto catalogoAreaAdministrativaDto) {

		catalogoAreaAdministrativaDto.setActivo(true);		
		catalogoAreaAdministrativaDto.setNivel(4);
		catalogoAreaAdministrativaDto.setActualizado(true);

		CatalogoAreaAdministrativa catalogoAreaAdministrativa = catAreaAdminRepository
				.save(this.convertEntity(catalogoAreaAdministrativaDto));

		return this.catalogoAreaAdministrativaMapperImpl.mapCatalogoAreaAdministrativa(catalogoAreaAdministrativa);
	}

	@Override
	@Transactional(readOnly = false)
	public CatalogoAreaAdministrativaDto actualizar(Long id,
			CatalogoAreaAdministrativaDto catalogoAreaAdministrativaDto) {

		Optional<CatalogoAreaAdministrativa> areaAdministrativa = catAreaAdminRepository.findById(id);

		if (!areaAdministrativa.isPresent()) {
			throw new RuntimeException("El área administrativa con id: " + id + " no existe.");
		}
		catalogoAreaAdministrativaDto.setActualizado(true);											 

		CatalogoAreaAdministrativa catalogoAreaAdministrativa = catAreaAdminRepository
				.save(this.convertEntity(catalogoAreaAdministrativaDto));

		return this.catalogoAreaAdministrativaMapperImpl.mapCatalogoAreaAdministrativa(catalogoAreaAdministrativa);
	}

	@Override
	@Transactional(readOnly = false)
	public void eliminar(Long id) {
		// TODO Auto-generated method stub
	}

	@Override
	public List<CatalogoAreaAdministrativaDto> listAll() {

		List<CatalogoAreaAdministrativa> areasAdministrativas = catAreaAdminRepository.findByNivel(4);

		return this.catalogoAreaAdministrativaMapperImpl.mapListaCatalogoAreaAdministrativa(areasAdministrativas);
	}
	
	@Override
	public List<CatalogoAreaAdministrativaDto> list() {

		List<CatalogoAreaAdministrativa> areasAdministrativas = catAreaAdminRepository.findByNivelAndActivo(4, true);

		return this.catalogoAreaAdministrativaMapperImpl.mapListaCatalogoAreaAdministrativa(areasAdministrativas);
	}

	@Transactional
	public CatalogoAreaAdministrativa convertEntity(CatalogoAreaAdministrativaDto catalogoAreaAdministrativaDto) {

		Optional<Municipio> municipio = municipioRepository.findById(catalogoAreaAdministrativaDto.getIdMunicipio());
		Optional<CatalogoEntidades> entidad = catalogoEntidadesRepository.findById(catalogoAreaAdministrativaDto.getIdEntidad());
		Optional<CatalogoEntidades> entidadPropia = null;
		
		if(catalogoAreaAdministrativaDto.getIdEntidadPropia() != null) {
			entidadPropia = catalogoEntidadesRepository.findById(catalogoAreaAdministrativaDto.getIdEntidadPropia());
		}
		
		if (!municipio.isPresent()) {
			throw new RuntimeException(
					"No se encontró el municipio: " + catalogoAreaAdministrativaDto.getDescripcionMunicipio());
		}

		if (!entidad.isPresent()) {
			throw new RuntimeException("No se encontró el objeto de tipo entidad: "
					+ catalogoAreaAdministrativaDto.getFormatoSalidaEntidad());
		}

		return catalogoAreaAdministrativaMapperImpl.populateCatalogoAreaAdministrativa(catalogoAreaAdministrativaDto,
				entidad.get(), municipio.get(), entidadPropia != null ? entidadPropia.get() : null);
	}

	@Override
	@Transactional
	public CatalogoAreaAdministrativaDto cambiarEstado(Long id, Boolean estado) {

		Optional<CatalogoAreaAdministrativa> catalogoAreaAdministrativa = catAreaAdminRepository.findById(id);

		if (estado) {
			catalogoAreaAdministrativa.get().setActivo(Boolean.TRUE);
		} else {
			catalogoAreaAdministrativa.get().setActivo(Boolean.FALSE);
		}

		catAreaAdminRepository.save(catalogoAreaAdministrativa.get());

		return catalogoAreaAdministrativaMapperImpl.mapCatalogoAreaAdministrativa(catalogoAreaAdministrativa.get());
	}
	
	/**
	 * MÃ©todo que devuleve la lista de todas las areas administrativas
	 */
	@Override
	@Transactional
	public List<CatalogoAreaAdministrativaDto> listCatAreaAdminPorEntidad(Long idEntidad) {
		
		Optional<CatalogoEntidades> entidadConsulta = idEntidad != null
				? catalogoEntidadesRepository.findById(idEntidad)
				: null;
				
		List<CatalogoAreaAdministrativa> listCatAreaAdmin = catAreaAdminRepository.findByCatalogoEntidadesAndNivelAndActivo(entidadConsulta.get(), 4, true);

		return catalogoAreaAdministrativaMapperImpl.mapListaCatalogoAreaAdministrativa(listCatAreaAdmin);
	}

}
