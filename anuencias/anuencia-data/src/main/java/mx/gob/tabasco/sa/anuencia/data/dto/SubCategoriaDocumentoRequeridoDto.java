package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SubCategoriaDocumentoRequeridoDto {
	private Long id;
	private Boolean opcional;
	private String codigoDocumento;
	private String descripcionDocumento;
	private Boolean requiereProveedor;
	private SubCategoriaDto subCategoria;
	private Long idDocumento;
	private List<SubCategoriaDocumentoDto> subCategoriaDocumentoDtos;
	private Boolean activo;
}
