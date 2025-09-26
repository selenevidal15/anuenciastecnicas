package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoUnidadMedida;

@Data
@Getter
@Setter
public class ArticuloDto {
	private Long id;
	private String codigoArticulo;
	private String nombreArticulo;
	private Long idPartida;
	private Long idUnidadMedida;
	private Boolean activo;
	private String ebsOracle;
	
    CatalogoPartidas partida;	
	CatalogoUnidadMedida unidadMedida;

}
