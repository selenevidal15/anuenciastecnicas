package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.Date;
import java.util.Set;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProcesoDto {

	private Long id;

	private String codigoFlujo;

	private String codigoUsuario;

	private Date fechaRegistro;

	private Set<ProcesoNodoDto> procesoNodos;
}
