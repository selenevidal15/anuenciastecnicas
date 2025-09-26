package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.CatProveedoresDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatProveedores;
import mx.gob.tabasco.sa.anuencia.mapper.CatProveedoresMapper;

@Component
public class CatProveedoresMapperImpl implements CatProveedoresMapper {

	@Override
	public CatProveedoresDto mapProveedor(CatProveedores proveedor) {
		// TODO Auto-generated method stub
		CatProveedoresDto proveedorDto = new CatProveedoresDto();
		BeanUtils.copyProperties(proveedor, proveedorDto);
		return proveedorDto;
	}

	public List<CatProveedoresDto> mapProveedores(Collection<CatProveedores> listaConsulta) {
		// TODO Auto-generated method stub
		List<CatProveedoresDto> listaResponse = new ArrayList<>();
		
		listaResponse.addAll(listaConsulta.stream().map(proveedor -> {
			return this.mapProveedor(proveedor);
		}).collect(Collectors.toList()));
		
		return listaResponse;
	}

}
