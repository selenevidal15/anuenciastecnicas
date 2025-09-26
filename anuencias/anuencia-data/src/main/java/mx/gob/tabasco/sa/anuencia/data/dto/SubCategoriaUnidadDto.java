package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class SubCategoriaUnidadDto {
	private Long id;	
	private SubCategoriaDto subCategoriaDto;
	private UnidadMedidaDto unidadMedidaDto;
	private Boolean activo;
}
