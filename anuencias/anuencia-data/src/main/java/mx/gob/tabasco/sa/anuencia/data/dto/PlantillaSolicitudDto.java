package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PlantillaSolicitudDto {
	private Long id;
	private UserDto usuarioDestinatario;
	private UserDto usuarioDestinatarioAtencion;
	private String cuerpoPlantilla;
	private Date fechaInicioVigencia;
	private String tipo;
	private String nota;    
    private String leyenda;
    private Boolean activo;
}
