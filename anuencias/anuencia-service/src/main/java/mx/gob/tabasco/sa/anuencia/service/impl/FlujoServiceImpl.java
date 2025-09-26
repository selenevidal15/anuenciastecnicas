package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.FlujoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.NodoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ProcesoNodoDto;
import mx.gob.tabasco.sa.anuencia.data.model.Compuerta;
import mx.gob.tabasco.sa.anuencia.data.model.CompuertaTipo;
import mx.gob.tabasco.sa.anuencia.data.model.Flujo;
import mx.gob.tabasco.sa.anuencia.data.model.ProcesoCompuerta;
import mx.gob.tabasco.sa.anuencia.data.model.ProcesoNodo;
import mx.gob.tabasco.sa.anuencia.data.repository.FlujoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.ProcesoNodoRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.FlujoMapperImpl;
import mx.gob.tabasco.sa.anuencia.mapper.impl.NodoMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.FlujoService;

@Service
@Repository("flujoServiceImpl")
@Transactional(readOnly = true)
public class FlujoServiceImpl implements FlujoService {
	@Autowired
	private FlujoRepository flujoRepository;

	@Autowired
	private ProcesoNodoRepository procesoNodoRepository;

	private FlujoMapperImpl flujoMapperImpl = new FlujoMapperImpl();
	private NodoMapperImpl nodoMapperImpl = new NodoMapperImpl();

	@Override
	public FlujoDto getByCodigo(String codigo) {
		// TODO Auto-generated method stub
		Optional<Flujo> flujo = flujoRepository.findByCodigo(codigo);

		if (!flujo.isPresent()) {
			throw new RuntimeException("No se encontró el flujo -> " + codigo);
		}

		return flujoMapperImpl.mapFlujo(flujo.get());
	}

	@Override
	public FlujoDto getFirstActive() {
		// TODO Auto-generated method stub
		List<Flujo> flujosActivos = flujoRepository.findByActivo(Boolean.TRUE);

		if (flujosActivos.isEmpty()) {
			throw new RuntimeException("No se encontraron flujos activos");
		}

		return flujoMapperImpl.mapFlujo(flujosActivos.get(0));
	}

	@Override
	public List<NodoDto> getEventosCompuerta(Long idCompuerta) {
		// TODO Auto-generated method stub
		List<NodoDto> listaResponse = new ArrayList<>();
		ProcesoCompuerta procesoCompuerta = new ProcesoCompuerta();

		Optional<ProcesoNodo> procesoNodo = procesoNodoRepository.findById(idCompuerta);

		if (!procesoNodo.isPresent()) {
			throw new RuntimeException("No se encontró el nodo del proceso -> " + idCompuerta);
		}

		if (procesoNodo.get() instanceof ProcesoCompuerta) {
			procesoCompuerta = (ProcesoCompuerta) procesoNodo.get();
		} else {
			throw new RuntimeException("No se pudo obtener la compuerta del proceso -> " + idCompuerta);
		}

		if (procesoCompuerta.getNodo() instanceof Compuerta) {
			Compuerta compuertaBE = (Compuerta) procesoCompuerta.getNodo();
			if (compuertaBE.getCompuertaTipo().getCodigo().equals(CompuertaTipo.BASADA_EVENTO)) {
				listaResponse.addAll(compuertaBE.getSalidas().stream().map(salida -> {
					NodoDto nodoEvento = nodoMapperImpl.mapNodo(salida.getNodoDestino());
					return nodoEvento;
				}).collect(Collectors.toList()));
			}
		}

		return listaResponse;
	}

}
