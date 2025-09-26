package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoriaDto {
	private Long id;
	private String descripcion;
	private Integer orden;
	private String color;
	private Long idImagen;
	private String formatoSalida;
	private CatalogoColoresDto colorDto;
	private CatalogoImagenesDto imagenDto;
	private Boolean activo;
}
