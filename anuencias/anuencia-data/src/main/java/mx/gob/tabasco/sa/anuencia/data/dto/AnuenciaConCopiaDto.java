package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnuenciaConCopiaDto {
	private Long id;
	private String titulo;
	private String nombre;
	private String cargo;
	private Long idAnuencia;
	private Integer orden;
}
