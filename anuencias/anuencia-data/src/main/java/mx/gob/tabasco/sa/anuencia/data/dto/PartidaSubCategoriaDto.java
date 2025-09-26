package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class PartidaSubCategoriaDto {
	private Long id;
	private CategoriaDto categoriaDto;
	private SubCategoriaDto subCategoriaDto;
	private PartidaDto partidaDto;
	private Boolean activo;
	
}
