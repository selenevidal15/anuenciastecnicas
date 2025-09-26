package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SubCategoriaDto {
	private Long id;
	private String descripcion;
	private Integer orden;
	private CatalogoColoresDto color;
	private CatalogoImagenesDto imagen;
	private String categoria;
	private Long idCategoria;
	private List<SubCategoriaDocumentoRequeridoDto> documentosRequeridos;
	private UnidadMedidaDto unidadMedida;
	private Boolean activo;
}
