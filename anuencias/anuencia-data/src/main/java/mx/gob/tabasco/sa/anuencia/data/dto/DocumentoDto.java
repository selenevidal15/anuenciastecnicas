package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class DocumentoDto {
	
	private Long id;
	
	private String descripcion;
	
	private String codigo;
	
	private TipoDocumentoDto tipo;
		
	private Boolean activo;
	
	private Boolean requiereProveedor;
	
	private SubtipoDocumentoDto subtipoDocumento;
	
}


