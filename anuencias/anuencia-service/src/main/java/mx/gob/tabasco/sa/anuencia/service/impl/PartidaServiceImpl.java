package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.PartidaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoProyectos;
import mx.gob.tabasco.sa.anuencia.data.model.Ejercicio;
import mx.gob.tabasco.sa.anuencia.data.model.ProyectoPartida;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoPartidaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoProyectoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.EjercicioRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.ProyectoPartidaRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.PartidaMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.PartidaService;

@Service("partidaServiceImpl")
public class PartidaServiceImpl implements PartidaService {
	@Autowired
	CatalogoProyectoRepository proyectoRepository;
	
	@Autowired
	ProyectoPartidaRepository proyectoPartidaRepository;
	
	@Autowired
	CatalogoPartidaRepository partidaRepository;
	
	@Autowired
	EjercicioRepository ejercicioRepository;
	
	PartidaMapperImpl partidaMapperImpl = new PartidaMapperImpl();

	@Override
	public List<PartidaDto> listByProyecto(Long idProyecto) {
		// TODO Auto-generated method stub
		List<PartidaDto> listaResponse = new ArrayList<>();
		Optional<CatalogoProyectos> proyectoConsulta = proyectoRepository.findById(idProyecto);
		
		if(!proyectoConsulta.isPresent()) {
			throw new RuntimeException("No se encontró el proyecto -> " + idProyecto);
		}
		
		List<ProyectoPartida> listaConsulta = proyectoPartidaRepository.findByProyectoAndActivo(proyectoConsulta.get(), true);
		
		if(!listaConsulta.isEmpty() ) {
			listaResponse.addAll(listaConsulta.stream().map(proyPartida -> {
				return partidaMapperImpl.mapPartida(proyPartida.getPartida());
			}).collect(Collectors.toList()));
		}
		
		return listaResponse;
	}

	@Override
	public List<PartidaDto> listPartida() {
		List<PartidaDto> listaResponse = new ArrayList<>();
		
		List<CatalogoPartidas> listaConsulta = partidaRepository.findAll();
		
		if(!listaConsulta.isEmpty() ) {
			listaResponse = this.partidaMapperImpl.mapPartidas(listaConsulta);
		}
		
		return listaResponse;
	}
	
	
	@Override
	@Transactional(readOnly = false)
	public PartidaDto guardar(PartidaDto partida) {

		CatalogoPartidas saveObj = partidaRepository.save(this.convertEntity(partida));

		return this.partidaMapperImpl.mapPartida(saveObj);
	}
	
	
	@Override
	@Transactional(readOnly = false)
	public PartidaDto actualizar(PartidaDto partida, Long id) {

		Optional<CatalogoPartidas> partidaConsulta = partidaRepository.findById(id);

		if (!partidaConsulta.isPresent()) {
			throw new RuntimeException("La partida con id :" + " " + id + " " + "no existe");
		}

		CatalogoPartidas saveObj = partidaRepository.save(this.convertEntity(partida));

		return this.partidaMapperImpl.mapPartida(saveObj);
	}
	
	
	@Override
	@Transactional(readOnly = false)
	public PartidaDto getById(Long id) {
		Optional<CatalogoPartidas> partidaConsulta = partidaRepository.findById(id);

		if (!partidaConsulta.isPresent()) {
			throw new RuntimeException("La partida con id :" + " " + id + " " + "no existe");
		}

		return this.partidaMapperImpl.mapPartida(partidaConsulta.get());
	}
	
	@Override
	@Transactional(readOnly = false)
	public PartidaDto getByCodigo(String codigo){		
		
		Optional<CatalogoPartidas> partidaConsulta = partidaRepository.findByCodigo(codigo);

		if (!partidaConsulta.isPresent()) {
			throw new RuntimeException("La partida con codigo :" + " " + codigo + " " + "no existe");
		}

		return this.partidaMapperImpl.mapPartida(partidaConsulta.get());
	}
	
	@Override
	@Transactional(readOnly = false)
	public List<PartidaDto> getByCodigoList(String codigo){		
		List<PartidaDto> listaResponse = new ArrayList<>();
		List<CatalogoPartidas> listaConsulta = new ArrayList<>();
		List<CatalogoPartidas> listaPartida = new ArrayList<>();
		listaConsulta = partidaRepository.findAll();
				
		listaConsulta.forEach( partida ->{		
			if (partida.getCodigo().equalsIgnoreCase(codigo)) {
				listaPartida.add(partida);				
			}			
		});
		
		if(!listaPartida.isEmpty() ) {			
			listaResponse = this.partidaMapperImpl.mapPartidas(listaPartida);
		}else {			
			throw new RuntimeException("La partida con codigo :" + " " + codigo + " " + "no existe");
		}
		
		return listaResponse;		
	}
	
	
	@Transactional
	public CatalogoPartidas convertEntity(PartidaDto partidaDto) {		
		Optional<Ejercicio> ejercio = null;
		
		if(partidaDto.getEjercicio() != null) {
			ejercio= this.ejercicioRepository.findById(partidaDto.getEjercicio());
			
			if (ejercio == null) {
				throw new RuntimeException(
						"No se encontró el id del ejercicio presupuestal  => " + partidaDto.getEjercicio());
			}
		}
		
		return partidaMapperImpl.populatePartida(partidaDto, ejercio!= null ? ejercio.get(): null);
	}
	

}
