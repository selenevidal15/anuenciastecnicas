package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TablaColumnaDto {
    private Long id;
    private String columna;
    private String etiqueta;
    private Long orden;
    private String datoOpcional;
    private String metodoPrincipal;
    private String clazz;
    private String metodoAdicional;
}
