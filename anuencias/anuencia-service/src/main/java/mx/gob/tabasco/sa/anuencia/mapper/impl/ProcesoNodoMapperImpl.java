package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.ProcesoNodoDto;
import mx.gob.tabasco.sa.anuencia.data.model.Actividad;
import mx.gob.tabasco.sa.anuencia.data.model.Compuerta;
import mx.gob.tabasco.sa.anuencia.data.model.ProcesoActividad;
import mx.gob.tabasco.sa.anuencia.data.model.ProcesoCompuerta;
import mx.gob.tabasco.sa.anuencia.data.model.ProcesoNodo;
import mx.gob.tabasco.sa.anuencia.mapper.ProcesoNodoMapper;

@Component
public class ProcesoNodoMapperImpl implements ProcesoNodoMapper {
	@Autowired
	NodoMapperImpl nodoMapperImpl = new NodoMapperImpl();

	@Override
	public Set<ProcesoNodoDto> mapProcesoNodos(Set<ProcesoNodo> procesoNodos) {
		// TODO Auto-generated method stub
		Set<ProcesoNodoDto> nodoDtos = new HashSet<>();

		nodoDtos.addAll(procesoNodos.stream().map(procesoNodo -> {
			return this.mapProcesoNodo(procesoNodo);
		}).collect(Collectors.toSet()));

		return nodoDtos;
	}

	@Override
	public ProcesoNodoDto mapProcesoNodo(ProcesoNodo procesoNodo) {
		// TODO Auto-generated method stub
		ProcesoNodoDto procesoNodoDto = new ProcesoNodoDto();

		BeanUtils.copyProperties(procesoNodo, procesoNodoDto);
		procesoNodoDto.setIdProceso(procesoNodo.getProceso().getId());
		procesoNodoDto.setCodigoUsuarioRegistra(procesoNodo.getUsuarioRegistra().getUsuario());
		procesoNodoDto.setNodoDto(nodoMapperImpl.mapNodo(procesoNodo.getNodo()));

		if (procesoNodo instanceof ProcesoActividad) {
			procesoNodoDto.setFechaRealiza(((ProcesoActividad) procesoNodo).getFechaRealiza());
			procesoNodoDto.setCodigoUsuarioRealiza(((ProcesoActividad) procesoNodo).getUsuarioRealiza() != null
					? ((ProcesoActividad) procesoNodo).getUsuarioRealiza().getUsuario()
					: null);
			procesoNodoDto.setCodigoTipoActividad(((Actividad) procesoNodo.getNodo()).getActividadTipo().getCodigo());
			procesoNodoDto.setCodigoAccion(((Actividad) procesoNodo.getNodo()).getAccion().getCodigo());
		}

		if (procesoNodo instanceof ProcesoCompuerta) {
			procesoNodoDto.setFechaValida(((ProcesoCompuerta) procesoNodo).getFechaValida());
			procesoNodoDto.setCodigoUsuarioValida(((ProcesoCompuerta) procesoNodo).getUsuarioValida() != null
					? ((ProcesoCompuerta) procesoNodo).getUsuarioValida().getUsuario()
					: null);
			procesoNodoDto.setCodigoTipoCompuerta(((Compuerta) procesoNodo.getNodo()).getCompuertaTipo().getCodigo());
			procesoNodoDto.setNombreSecuenciaSalida(((ProcesoCompuerta) procesoNodo).getSecuenciaSalida() != null
					? ((ProcesoCompuerta) procesoNodo).getSecuenciaSalida().getNombre()
					: null);
		}

		return procesoNodoDto;
	}

}
