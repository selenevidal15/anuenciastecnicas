package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.ProyectoPartidaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoProyectos;
import mx.gob.tabasco.sa.anuencia.data.model.ProyectoPartida;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoPartidaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoProyectoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.ProyectoPartidaRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.ProyectoPartidaMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.ProyectoPartidaService;

@Service("proyectoPartidaServiceImpl")
@Transactional(readOnly = true)
public class ProyectoPartidaServiceImpl implements ProyectoPartidaService {
	@Autowired
	ProyectoPartidaRepository proyectoPartidaRepository;

	@Autowired
	CatalogoProyectoRepository proyectoRepository;

	@Autowired
	CatalogoPartidaRepository partidaRepository;

	ProyectoPartidaMapperImpl impl = new ProyectoPartidaMapperImpl();

	@Override
	@Transactional
	public List<ProyectoPartidaDto> list() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	@Transactional
	public ProyectoPartidaDto guardar(ProyectoPartidaDto proyecto) {

		proyecto.setActivo(Boolean.TRUE);
		ProyectoPartida saveObj = this.proyectoPartidaRepository.save(this.convertEntity(proyecto));

		return this.impl.mapProyectoPartida(saveObj);
	}

	@Override
	@Transactional
	public ProyectoPartidaDto actualizar(ProyectoPartidaDto proyecto, Long id) {
		Optional<ProyectoPartida> validaExistencia = this.proyectoPartidaRepository.findById(id);

		if (!validaExistencia.isPresent()) {
			throw new RuntimeException("No se encontró el Proyecto-Partida  => " + id);
		}

		ProyectoPartida saveObj = this.proyectoPartidaRepository.save(this.convertEntity(proyecto));

		return this.impl.mapProyectoPartida(saveObj);
	}

	@Override
	@Transactional
	public ProyectoPartidaDto eliminar(Long id) {

		Optional<ProyectoPartida> proyectoPartidaConsulta = this.proyectoPartidaRepository.findById(id);

		if (!proyectoPartidaConsulta.isPresent()) {
			throw new RuntimeException("No se encontró el id del proyecto  partida => " + id);
		}

		this.proyectoPartidaRepository.delete(proyectoPartidaConsulta.get());

		return null;
	}

	@Override
	public ProyectoPartidaDto getById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ProyectoPartidaDto> listaPorProyecto(Long idProyecto) {
		Optional<CatalogoProyectos> proyecto = this.proyectoRepository.findById(idProyecto);

		List<ProyectoPartida> proyectoPartidaLista = this.proyectoPartidaRepository.findByProyectoAndActivo(proyecto.get(), true);

		if (!proyecto.isPresent()) {
			throw new RuntimeException("No se encontró el id del proyecto  => " + idProyecto);
		}

		return this.impl.mapProyectoPartidas(proyectoPartidaLista);
	}

	@Transactional
	public ProyectoPartida convertEntity(ProyectoPartidaDto proyectoPartidaDto) {
		Optional<CatalogoProyectos> proyecto = null;
		Optional<CatalogoPartidas> partida = null;

		if (proyectoPartidaDto.getProyecto().getId() != null) {
			proyecto = this.proyectoRepository.findById(proyectoPartidaDto.getProyecto().getId());
		}

		if (proyectoPartidaDto.getPartida().getId() != null) {
			partida = this.partidaRepository.findById(proyectoPartidaDto.getPartida().getId());
		}

		if (proyectoPartidaDto != null && proyectoPartidaDto.getId() == null) {
			Optional<ProyectoPartida> validExistencia = this.proyectoPartidaRepository
					.findByProyectoAndPartida(proyecto.get(), partida.get());

			if (validExistencia.isPresent()) {
				throw new RuntimeException("Ya existe la asociación del proyecto con código=> "
						+ proyecto.get().getCodigo() + " con la partida con código=>" + partida.get().getCodigo());
			}
		}

		return impl.populateProyectoPartida(proyectoPartidaDto, proyecto != null ? proyecto.get() : null,
				partida != null ? partida.get() : null);
	}
}
