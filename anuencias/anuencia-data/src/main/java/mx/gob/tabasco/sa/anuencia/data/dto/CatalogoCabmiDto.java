package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Getter;
import lombok.Setter;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;


@Getter
@Setter
public class CatalogoCabmiDto {
	private Long id;
	private String codigoCabmi;
	private String nombreCabmi;
	private Boolean activo;
	CatalogoPartidas partida;	
	private String formatoSalida;

}
