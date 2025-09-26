package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class ProyectoPartidaDto {
	Long id;
	ProyectoDto proyecto;
	PartidaDto partida;
	Boolean activo;
}
