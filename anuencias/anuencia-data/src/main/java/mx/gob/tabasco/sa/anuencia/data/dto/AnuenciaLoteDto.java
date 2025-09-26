package mx.gob.tabasco.sa.anuencia.data.dto;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnuenciaLoteDto {
	private Long id;
	private Long idAnuencia;
	private Long numeroLote;
	private String descripcionLote;
	private String descripcionLoteAbrev;
	private Long cantidad;
	private BigDecimal precioUnitario;
	private BigDecimal valorUnitario;
	private BigDecimal baseCalculoIva;
	private BigDecimal iva;
	private BigDecimal precioFinal;
	private BigDecimal monto;
	private Boolean activo;
	private ProyectoDto proyecto;
	private PartidaDto partida;
	private ArticuloDto articulo;
	private CategoriaDto categoria;
	private SubCategoriaDto subCategoria;
	private String descripcionCategoria;
	private String descripcionSubCategoria;
	private UnidadMedidaDto unidadMedidaDto;
}
