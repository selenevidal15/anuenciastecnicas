package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PlantillaOficioDto {
	private Long id;
	private String nombreLogo;
	private String logoRuta;
	private UserDto usuario;
	private String contenidoPlantilla;
	private CatalogoAreaAdministrativaDto areaAdministrativa;
	private Date fechaInicioVigencia;
	private String tipo;
	private Long idLogo;    
    private Boolean activo;
    private String leyenda;
}
