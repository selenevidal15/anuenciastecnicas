package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class ProyectoDto {
	private Long id;
	private String codigo;
	private String nombre;
	private String codigoEntidad;
	private Long ejercicio;
	private String formatoSalida;
	private Long idPrograma;
	private Long idAreaAdministrativa;
	private Long idEntidad;
	private Boolean gastoCorriente;
	
	CatalogoAreaAdministrativaDto unidadAdministrativa;
	CatalogoEntidadesDto entidad;
	CatalogoProgramaDto programa;
}
