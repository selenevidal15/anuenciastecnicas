package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.List;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class AnuenciaDocumentorequeridoDto {
	private Long id;
	private Boolean opcional;
	private String codigo;
	private String descripcion;
	private Boolean requiereProveedor;
	private String nombreArchivo;
	private List<AnuenciaDocumentoDto> anuenciaDocumentoDtos;
	private TipoAnuenciaDto tipoAnuenciaDto;
	private Long idDocumento;
	private Boolean activo;
	private String tipoDocumento;
}
