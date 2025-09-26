package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.EjercicioDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ProyectoDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoAreaAdministrativa;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoEntidades;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPrograma;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoProyectos;
import mx.gob.tabasco.sa.anuencia.data.model.Ejercicio;
import mx.gob.tabasco.sa.anuencia.data.repository.CatAreaAdminRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoEntidadesRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoProgramaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoProyectoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.EjercicioRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.EjercicioMapperImpl;
import mx.gob.tabasco.sa.anuencia.mapper.impl.ProyectoMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.ProyectoService;

@Service("proyectoServiceImpl")
public class ProyectoServiceImpl implements ProyectoService {
	@Autowired
	CatalogoProyectoRepository proyectoRepository;

	@Autowired
	CatalogoEntidadesRepository entidadRepository;

	@Autowired
	CatAreaAdminRepository areaAdministrativaRepository;

	@Autowired
	CatalogoProgramaRepository catalogoProgramaRepository;

	@Autowired
	EjercicioRepository ejercicioRepository;
	
	ProyectoMapperImpl proyectoMapperImpl = new ProyectoMapperImpl();

	EjercicioMapperImpl ejercicioMapperImpl = new EjercicioMapperImpl();
	@Override
	public List<ProyectoDto> list(Long idEntidad) {
		// TODO Auto-generated method stub
		List<ProyectoDto> listaResponse = new ArrayList<>();
		
		Optional<Ejercicio> ejercicioActual = this.ejercicioRepository.findByActivoIsTrue();
		if(!ejercicioActual.isPresent()) {
			throw new RuntimeException("No se encontro el ejercicio presupuestal Vigente.");
			
		}

		CatalogoEntidades catalogoEntidades = new CatalogoEntidades();
		catalogoEntidades.setId(idEntidad);

		CatalogoProyectos catalogoProyectos = new CatalogoProyectos();
		catalogoProyectos.setEntidad(catalogoEntidades);
		catalogoProyectos.setEjercicio(ejercicioActual.get());
		
		List<CatalogoProyectos> listaConsulta = proyectoRepository.findAll(Example.of(catalogoProyectos));		

		if (!listaConsulta.isEmpty()) {
			listaResponse.addAll(proyectoMapperImpl.mapProyectos(listaConsulta));
		}

		return listaResponse;
	}

	@Override
	@Transactional(readOnly = false)
	public ProyectoDto guardar(ProyectoDto proyecto) {

		CatalogoProyectos saveObj = proyectoRepository.save(this.convertEntity(proyecto));

		return this.proyectoMapperImpl.mapProyecto(saveObj);
	}

	@Override
	@Transactional(readOnly = false)
	public ProyectoDto actualizar(ProyectoDto proyecto, Long id) {

		Optional<CatalogoProyectos> proyectoConsulta = proyectoRepository.findById(id);

		if (!proyectoConsulta.isPresent()) {
			throw new RuntimeException("El proyecto con id :" + " " + id + " " + "no existe");
		}

		CatalogoProyectos saveObj = proyectoRepository.save(this.convertEntity(proyecto));

		return this.proyectoMapperImpl.mapProyecto(saveObj);
	}

	@Override
	@Transactional(readOnly = false)
	public ProyectoDto eliminar(Long id) {
		Optional<CatalogoProyectos> proyectoConsulta = proyectoRepository.findById(id);

		if (!proyectoConsulta.isPresent()) {
			throw new RuntimeException("El proyecto con id :" + " " + id + " " + "no existe");
		}

		return this.proyectoMapperImpl.mapProyecto(proyectoConsulta.get());
	}

	@Override
	@Transactional(readOnly = false)
	public ProyectoDto getById(Long id) {
		Optional<CatalogoProyectos> proyectoConsulta = proyectoRepository.findById(id);

		if (!proyectoConsulta.isPresent()) {
			throw new RuntimeException("El proyecto con id :" + " " + id + " " + "no existe");
		}

		return this.proyectoMapperImpl.mapProyecto(proyectoConsulta.get());
	}

	@Override
	@Transactional(readOnly = false)
	public List<ProyectoDto> listaProyectos() {
		
		Optional<Ejercicio> ejercicioActual = this.ejercicioRepository.findByActivoIsTrue();
		
		if(!ejercicioActual.isPresent()) {
			throw new RuntimeException("No se encontro el ejercicio presupuestal Vigente.");
			
		}
		
		return this.proyectoMapperImpl.mapProyectos(this.proyectoRepository.findAllByEjercicio(ejercicioActual.get()));
	}

	@Transactional
	public CatalogoProyectos convertEntity(ProyectoDto proyectoDto) {
		Optional<CatalogoAreaAdministrativa> area = null;
		Optional<CatalogoEntidades> entidad = null;
		Optional<CatalogoPrograma> programa = null;
		Optional<Ejercicio> ejercio = null;

		if (proyectoDto.getIdEntidad() != null) {
			entidad = entidadRepository.findById(proyectoDto.getIdEntidad());

			if (entidad == null) {
				throw new RuntimeException("No se encontró el id de la entidad  => " + proyectoDto.getIdEntidad());
			}

		}

		if (proyectoDto.getIdAreaAdministrativa() != null) {
			area = this.areaAdministrativaRepository.findById(proyectoDto.getIdAreaAdministrativa());

			if (area == null) {
				throw new RuntimeException(
						"No se encontró el id del area administrativa  => " + proyectoDto.getIdAreaAdministrativa());
			}
		}

		if (proyectoDto.getIdPrograma() != null) {
			programa = this.catalogoProgramaRepository.findById(proyectoDto.getIdPrograma());
		}

		if(proyectoDto.getEjercicio() != null) {
			ejercio= this.ejercicioRepository.findById(proyectoDto.getEjercicio());
			
			if (ejercio == null) {
				throw new RuntimeException(
						"No se encontró el id del ejercicio presupuestal  => " + proyectoDto.getEjercicio());
			}
		}
		
		return proyectoMapperImpl.populateProyecto(proyectoDto, area != null ? area.get() : null,
				entidad != null ? entidad.get() : null, programa != null ? programa.get() : null,ejercio!= null ? ejercio.get(): null);
	}

	@Override
	public EjercicioDto obtenerEjercicioVigente() {
		Optional<Ejercicio> ejercicioActual = this.ejercicioRepository.findByActivoIsTrue();
		
		if(!ejercicioActual.isPresent()) {
			throw new RuntimeException("No se encontro el ejercicio presupuestal Vigente.");
			
		}
		
		return this.ejercicioMapperImpl.mapEjercicio(ejercicioActual.get());
	}
	
}
