package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.Date;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import mx.gob.tabasco.sa.anuencia.data.dto.ProcesoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ProcesoNodoDto;
import mx.gob.tabasco.sa.anuencia.data.model.Compuerta;
import mx.gob.tabasco.sa.anuencia.data.model.CompuertaExclusiva;
import mx.gob.tabasco.sa.anuencia.data.model.CompuertaTipo;
import mx.gob.tabasco.sa.anuencia.data.model.Evento;
import mx.gob.tabasco.sa.anuencia.data.model.EventoTipo;
import mx.gob.tabasco.sa.anuencia.data.model.Flujo;
import mx.gob.tabasco.sa.anuencia.data.model.Nodo;
import mx.gob.tabasco.sa.anuencia.data.model.NodoTipo;
import mx.gob.tabasco.sa.anuencia.data.model.Proceso;
import mx.gob.tabasco.sa.anuencia.data.model.ProcesoActividad;
import mx.gob.tabasco.sa.anuencia.data.model.ProcesoCompuerta;
import mx.gob.tabasco.sa.anuencia.data.model.ProcesoNodo;
import mx.gob.tabasco.sa.anuencia.data.model.Secuencia;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.repository.FlujoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.ProcesoNodoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.ProcesoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.UserRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.ProcesoMapperImpl;
import mx.gob.tabasco.sa.anuencia.mapper.impl.ProcesoNodoMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.ProcesoService;

@Service
@Repository("procesoServiceImpl")
@Transactional(readOnly = true)
public class ProcesoServiceImpl implements ProcesoService {
	@Autowired
	private ProcesoRepository procesoRepository;

	@Autowired
	private ProcesoNodoRepository procesoNodoRepository;

	@Autowired
	private FlujoRepository flujoRepository;

	@Autowired
	private UserRepository userRepository;

	private ProcesoMapperImpl procesoMapperImpl = new ProcesoMapperImpl();

	private ProcesoNodoMapperImpl procesoNodoMapperImpl = new ProcesoNodoMapperImpl();
	
	@Override
	@Transactional
	public ProcesoDto crear(ProcesoDto procesoDto) {
		// TODO Auto-generated method stub
		Proceso proceso = new Proceso();

		// Obtener el usuario que registra la solicitud
		User usuario = userRepository.findByUsuario(procesoDto.getCodigoUsuario());

		// Obtener el flujo para la solicitud
		Optional<Flujo> flujo = flujoRepository.findByCodigo(procesoDto.getCodigoFlujo());

		if (!flujo.isPresent()) {
			throw new RuntimeException("No se encontró el flujo -> " + procesoDto.getCodigoFlujo());
		}

		proceso.setFechaRegistro(new Date());
		proceso.setUsuario(usuario);
		proceso.setFlujo(flujo.get());

		procesoRepository.save(proceso);

		this.iniciar(proceso, usuario);

		ProcesoDto procesoDtoResult = procesoMapperImpl.mapProceso(proceso);

		return procesoDtoResult;
	}

	@Override
	@Transactional
	public void iniciar(Proceso proceso, User usuario) {
		// Generar el procesoNodo que marca el inicio de el proceso

		Nodo nodoInicio = proceso.getFlujo().getNodos().stream()
				.filter(nodo -> NodoTipo.EVENTO.equals(nodo.getNodoTipo().getCodigo()))
				.filter(evento -> EventoTipo.EVENTO_INICIO.equals(((Evento) evento).getEventoTipo().getCodigo()))
				.collect(Collectors.toList()).get(0);

		Set<ProcesoNodo> procesoNodos = new HashSet<>();

		ProcesoNodo procesoNodoInicio = crearProcesoNodo(proceso, nodoInicio, usuario);

		procesoNodos.add(procesoNodoInicio);

		if (!CollectionUtils.isEmpty(nodoInicio.getSalidas())) {
			procesoNodos.add(avanzarSecuencia(proceso,
					nodoInicio.getSalidas().stream().collect(Collectors.toList()).get(0), usuario));
		}

		proceso.setProcesoNodos(procesoNodos);
	}

	@Override
	@Transactional
	public ProcesoDto crearProcesoNodoDesvalida(ProcesoDto procesoDto, String observacion, String codigoUsuario) {			
		
		User usuario = userRepository.findByUsuario(codigoUsuario);
				
		Optional<Proceso> proceso = procesoRepository.findById(procesoDto.getId());
		
		if (!proceso.isPresent()) {
			throw new RuntimeException("No se encontró el proceso -> " + procesoDto.getId());
		}
		
		// Obtener el flujo para la solicitud
		Optional<Flujo> flujo = flujoRepository.findByCodigo(procesoDto.getCodigoFlujo());

		if (!flujo.isPresent()) {
			throw new RuntimeException("No se encontró el flujo -> " + procesoDto.getCodigoFlujo());
		}

		proceso.get().setFechaRegistro(new Date());
		proceso.get().setUsuario(usuario);
		proceso.get().setFlujo(flujo.get());
				
		Nodo nodoDesvalidar = proceso.get().getFlujo().getNodos().stream().filter(nodo -> Nodo.NODO_DES_VALIDAR.equals(nodo.getCodigo())).collect(Collectors.toList()).get(0);
		
		Set<ProcesoNodo> procesoNodos = new HashSet<>();		
		ProcesoNodo procesoNodo = crearProcesoNodo(proceso.get(), nodoDesvalidar, usuario);		
		ProcesoNodoDto nodoDesvalidaDto =  procesoNodoMapperImpl.mapProcesoNodo(procesoNodo);
		nodoDesvalidaDto.setObservacion(observacion);
		procesoNodos.add(procesoNodo);	
				
		//v1		
		//this.realizarActividad(nodoDesvalidaDto,codigoUsuario);
		//return procesoMapperImpl.mapProceso(proceso.get());
		
		//v2
		//return realizarActividad(nodoDesvalidaDto, codigoUsuario);
		
		//v3-no regresa la actividad desvalidar
		ProcesoDto mproc = this.realizarActividad(nodoDesvalidaDto,codigoUsuario);		
		return procesoMapperImpl.mapProceso(proceso.get());
	} 	
	
	@Override
	@Transactional
	public ProcesoNodo crearProcesoNodo(Proceso proceso, Nodo nodo, User usuario) {
		// TODO Auto-generated method stub
		if (nodo.getNodoTipo().getCodigo().equals(NodoTipo.ACTIVIDAD)) {
			ProcesoActividad procesoActividad = new ProcesoActividad();
			procesoActividad.setFechaRegistro(new Date());
			procesoActividad.setProceso(proceso);
			procesoActividad.setNodo(nodo);
			procesoActividad.setUsuarioRegistra(usuario);

			procesoNodoRepository.save(procesoActividad);

			return procesoActividad;
		} else if (nodo.getNodoTipo().getCodigo().equals(NodoTipo.COMPUERTA)) {
			ProcesoCompuerta procesoCompuerta = new ProcesoCompuerta();
			procesoCompuerta.setFechaRegistro(new Date());
			procesoCompuerta.setProceso(proceso);
			procesoCompuerta.setNodo(nodo);
			procesoCompuerta.setUsuarioRegistra(usuario);

			procesoNodoRepository.save(procesoCompuerta);

			return procesoCompuerta;
		} else {
			ProcesoNodo procesoNodo = new ProcesoNodo();
			procesoNodo.setFechaRegistro(new Date());
			procesoNodo.setProceso(proceso);
			procesoNodo.setNodo(nodo);
			procesoNodo.setUsuarioRegistra(usuario);

			procesoNodoRepository.save(procesoNodo);

			return procesoNodo;
		}
	}

	@Override
	@Transactional
	public ProcesoNodo avanzarSecuencia(Proceso proceso, Secuencia secuencia, User usuario) {
		// TODO Auto-generated method stub
		return crearProcesoNodo(proceso, secuencia.getNodoDestino(), usuario);
	}

	@Override
	@Transactional
	public ProcesoDto realizarActividad(ProcesoNodoDto procesoNodoDto, String codigoUsuario) {
		// Obtener el usuario que realiza la actividad
		User usuarioRealiza = userRepository.findByUsuario(codigoUsuario);

		Optional<ProcesoNodo> procesoActividad = procesoNodoRepository.findById(procesoNodoDto.getId());

		if (!procesoActividad.isPresent()) {
			throw new RuntimeException("No se encontró la actividad -> " + procesoNodoDto.getId());
		}

		if (procesoActividad.get() instanceof ProcesoActividad) {
			// TODO Tarea especifica para marcar una actividad como realizada
			((ProcesoActividad) procesoActividad.get()).setFechaRealiza(new Date());
			((ProcesoActividad) procesoActividad.get()).setUsuarioRealiza(usuarioRealiza);
			((ProcesoActividad) procesoActividad.get()).setObservacion(procesoNodoDto.getObservacion());

			procesoNodoRepository.save(procesoActividad.get());

			procesoActividad.get().getProceso().getProcesoNodos()
					.add(avanzarSecuencia(procesoActividad.get().getProceso(),
							procesoActividad.get().getNodo().getSalidas().stream().collect(Collectors.toList()).get(0),
							usuarioRealiza));
		} else {
			throw new RuntimeException("No se pudo obtener la actividad -> " + procesoNodoDto.getNodoDto().getCodigo());
		}

		return procesoMapperImpl.mapProceso(procesoActividad.get().getProceso());
	}

	@Override
	@Transactional
	public ProcesoDto validarCompuertaExclusiva(ProcesoNodoDto compuerta, String codigoValidar, String codigoUsuario) {
		ProcesoCompuerta procesoCompuerta = new ProcesoCompuerta();

		// Obtener el usuario que valida la compuerta
		User usuarioValida = userRepository.findByUsuario(codigoUsuario);

		// TODO Tarea especifica para llevar a cabo la validacion de una compuerta
		// exclusiva
		Optional<ProcesoNodo> procesoNodo = procesoNodoRepository.findById(compuerta.getId());

		if (!procesoNodo.isPresent()) {
			throw new RuntimeException("No se encontró el nodo del proceso -> " + compuerta.getId());
		}

		if (procesoNodo.get() instanceof ProcesoCompuerta) {
			procesoCompuerta = (ProcesoCompuerta) procesoNodo.get();
		} else {
			throw new RuntimeException("No se pudo obtener la compuerta del proceso -> " + compuerta.getId());
		}

		if (procesoCompuerta.getNodo() instanceof CompuertaExclusiva) {
			CompuertaExclusiva compuertaExclusiva = (CompuertaExclusiva) procesoNodo.get().getNodo();

			if (compuertaExclusiva.getCodigoEstado().equals(codigoValidar)) {
				procesoCompuerta.getProceso().getProcesoNodos().add(avanzarSecuencia(procesoNodo.get().getProceso(),
						compuertaExclusiva.getSecuenciaVerdadero(), usuarioValida));

				procesoCompuerta.setSecuenciaSalida(compuertaExclusiva.getSecuenciaVerdadero());
			} else {
				procesoCompuerta.getProceso().getProcesoNodos().add(avanzarSecuencia(procesoNodo.get().getProceso(),
						compuertaExclusiva.getSecuenciaFalso(), usuarioValida));

				procesoCompuerta.setSecuenciaSalida(compuertaExclusiva.getSecuenciaFalso());
			}
		} else {
			throw new RuntimeException(
					"No se pudo obtener la compuerta exclusiva -> " + procesoNodo.get().getNodo().getCodigo());
		}

		// Actualizar la compuerta del proceso
		procesoCompuerta.setFechaValida(new Date());
		procesoCompuerta.setUsuarioValida(usuarioValida);
		procesoNodoRepository.save(procesoCompuerta);

		return procesoMapperImpl.mapProceso(procesoCompuerta.getProceso());

	}

	@Override
	@Transactional
	public ProcesoDto validarCompuertaBasadaEvento(ProcesoNodoDto compuerta, String codigoEvento,
			String codigoUsuario) {
		// TODO Tarea especifica para llevar a cabo la validacion de una compuerta
		// basada en eventos
		// Obtener el usuario que valida la compuerta
		ProcesoCompuerta procesoCompuerta = new ProcesoCompuerta();
		User usuarioValida = userRepository.findByUsuario(codigoUsuario);
		
		Optional<ProcesoNodo> procesoNodo = procesoNodoRepository.findById(compuerta.getId());
		
		if (!procesoNodo.isPresent()) {
			throw new RuntimeException("No se encontró el nodo del proceso -> " + compuerta.getId());
		}

		if (procesoNodo.get() instanceof ProcesoCompuerta) {		
			procesoCompuerta = (ProcesoCompuerta) procesoNodo.get();
		} else {			
			throw new RuntimeException("No se pudo obtener la compuerta del proceso -> " + compuerta.getId());
		}

		if (procesoCompuerta.getNodo() instanceof Compuerta) {			
			Compuerta compuertaBE = (Compuerta) procesoCompuerta.getNodo();
			if (compuertaBE.getCompuertaTipo().getCodigo().equals(CompuertaTipo.BASADA_EVENTO)) {				
				// Si la compuerta del proceso es basada en eventos
				Secuencia secuenciaEvento = compuertaBE.getSalidas().stream().filter(secuencia -> {					
					if (secuencia.getNodoDestino().getCodigo().equals(codigoEvento)) {
						return true;
					} else {
						return false;
					}
				}).collect(Collectors.toList()).get(0);
				
				// Guardar la bitacora del evento
				Nodo nodoEvento = secuenciaEvento.getNodoDestino();
				ProcesoNodo procesoNodoEvento = crearProcesoNodo(procesoCompuerta.getProceso(), nodoEvento,
						usuarioValida);
				
				procesoCompuerta.getProceso().getProcesoNodos().add(procesoNodoEvento);

				// Generar la tarea del flujo que corresponde al evento
				if (!CollectionUtils.isEmpty(nodoEvento.getSalidas())) {
					procesoCompuerta.getProceso().getProcesoNodos().add(avanzarSecuencia(procesoCompuerta.getProceso(),
							nodoEvento.getSalidas().stream().collect(Collectors.toList()).get(0), usuarioValida));
				}

				procesoCompuerta.setSecuenciaSalida(secuenciaEvento);

			} else {
				throw new RuntimeException(
						"No se pudo obtener la compuerta basada en eventos -> " + compuertaBE.getCodigo());
			}
		} else {
			throw new RuntimeException(
					"No se pudo obtener la compuerta basada en eventos -> " + procesoCompuerta.getNodo().getCodigo());
		}

		// Actualizar la compuerta del proceso
		procesoCompuerta.setFechaValida(new Date());
		procesoCompuerta.setUsuarioValida(usuarioValida);
		procesoNodoRepository.save(procesoCompuerta);
		return procesoMapperImpl.mapProceso(procesoCompuerta.getProceso());
	}
}
