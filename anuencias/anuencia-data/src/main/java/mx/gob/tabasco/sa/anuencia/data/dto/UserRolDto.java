package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRolDto {
	List<RolDto> rolesDisponibles;
	List<RolDto> rolesAsignados;
}
