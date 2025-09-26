package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class TipoDocumentoDto {
	
	private Long id;
	
	private String codigo;
	
	private String descripcion;
	
	private Integer orden;
	
	private CatalogoColoresDto color;
	
	private CatalogoImagenesDto imagen;
	
	private Boolean activo;

}
