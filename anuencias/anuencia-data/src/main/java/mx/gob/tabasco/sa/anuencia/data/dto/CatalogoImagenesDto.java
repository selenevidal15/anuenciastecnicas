package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class CatalogoImagenesDto {
	private Long id;
	
	private String nombre;
	
	private String ruta;
	
	private String descripcion;

}
