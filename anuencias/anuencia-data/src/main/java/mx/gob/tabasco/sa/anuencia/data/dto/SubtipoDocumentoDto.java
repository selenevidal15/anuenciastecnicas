package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class SubtipoDocumentoDto {
	
	private Long id;
	
	private String descripcion;
	
	private Integer orden;
	
	private TipoDocumentoDto tipoDocumento;
	
	private CatalogoColoresDto color;
	
	private CatalogoImagenesDto imagen;
	
	private Boolean activo;

}
