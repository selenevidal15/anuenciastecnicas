package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import mx.gob.tabasco.sa.anuencia.data.dto.AccionDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ModuloDto;
import mx.gob.tabasco.sa.anuencia.data.model.Modulo;
import mx.gob.tabasco.sa.anuencia.mapper.ModuloMapper;

@Component
public class ModuloMapperImpl implements ModuloMapper {
	@Autowired
	AccionMapperImpl accionImpl = new AccionMapperImpl();

	@Override
	public ModuloDto mapModulo(Modulo modulo) {
		ModuloDto moduloDto = new ModuloDto();
		List<AccionDto> listaAccionDto = new ArrayList<AccionDto>();

		BeanUtils.copyProperties(modulo, moduloDto);

		if (!CollectionUtils.isEmpty(modulo.getAccion())) {

			listaAccionDto.addAll(modulo.getAccion().stream().map(accion -> {
				AccionDto accionDto = accionImpl.mapAccion(accion);

				return accionDto;
			}).collect(Collectors.toList()));

			moduloDto.setListaAccionDto(listaAccionDto);
		}

		return moduloDto;
	}

	@Override
	public List<ModuloDto> mapModulos(Collection<Modulo> listaModulos) {
		List<ModuloDto> listaModuloAccion = new ArrayList<ModuloDto>();

		if (!CollectionUtils.isEmpty(listaModulos)) {

			listaModuloAccion.addAll(listaModulos.stream().map(modulo -> {
				ModuloDto moduloDto = this.mapModulo(modulo);
				return moduloDto;
				
			}).collect(Collectors.toList()));

		}

		return listaModuloAccion;
	}

}
