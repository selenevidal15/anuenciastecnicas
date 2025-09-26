package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PlantillaDictamenVistoBuenoDto {
	private Long id;
	private String nombreLogo;
	private UserDto usuario;
	private String fundamentoLegal;
	private String dictamen;
	private String piePlantilla;
	private String notaPlantilla;
	private Date fechaInicioVigencia;
	private String folioOficioRespuesta; 
	private String tipo;
	private Long idLogo;
    private Date fechaActualizacion;
    private String leyenda;
}
