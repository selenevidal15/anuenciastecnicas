package mx.gob.tabasco.sa.anuencia.mapper.impl;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.ProcesoDto;
import mx.gob.tabasco.sa.anuencia.data.model.Proceso;
import mx.gob.tabasco.sa.anuencia.mapper.ProcesoMapper;

@Component
public class ProcesoMapperImpl implements ProcesoMapper {
	@Autowired
	ProcesoNodoMapperImpl procesoNodoMapperImpl = new ProcesoNodoMapperImpl();

	@Override
	public ProcesoDto mapProceso(Proceso proceso) {
		// TODO Auto-generated method stub

		ProcesoDto procesoDto = new ProcesoDto();

		BeanUtils.copyProperties(proceso, procesoDto);

		procesoDto.setCodigoUsuario(proceso.getUsuario().getUsuario());
		procesoDto.setCodigoFlujo(proceso.getFlujo().getCodigo());
		procesoDto.setProcesoNodos(procesoNodoMapperImpl.mapProcesoNodos(proceso.getProcesoNodos()));

		return procesoDto;
	}

}
