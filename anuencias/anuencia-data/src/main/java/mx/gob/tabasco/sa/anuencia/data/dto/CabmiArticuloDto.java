package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CabmiArticuloDto {
	Long id;
	CatalogoCabmiDto cabmi;
	ArticuloDto articulo;
	Boolean activo;
}
