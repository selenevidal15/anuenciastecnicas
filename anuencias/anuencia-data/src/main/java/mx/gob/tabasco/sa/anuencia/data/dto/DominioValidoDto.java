package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class DominioValidoDto {
	
	private Long id;
	
	private String dominio;	
	
	private boolean activo;
	
}
