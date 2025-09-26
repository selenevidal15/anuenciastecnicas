package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RolDetalleDto {
	private RolDto rolDto;
	private List<PermisoDto> listaPermisos;
	private List <ModuloDto> listaModuloAccion;
}
