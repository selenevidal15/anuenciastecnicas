package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AccionDto {
    private Long id;
    private String codigo;
    private String formatoSalida;
    private Boolean activo;
    private Boolean asignado;
}
