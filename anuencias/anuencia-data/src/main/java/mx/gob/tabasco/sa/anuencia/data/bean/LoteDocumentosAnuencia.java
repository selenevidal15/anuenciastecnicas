package mx.gob.tabasco.sa.anuencia.data.bean;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoteDocumentosAnuencia {
	//anuencia_lotes
	private Long idLote;
	private Long numeroLote;
	
	//cat_documentos
	private String tipoDocumento;
	
	//subcategoria_documento
	private String descripcion;
	private String nombre;
	private String ruta;
	private String hashDocumento;
	
	public LoteDocumentosAnuencia(Long idLote,Long numeroLote, String tipoDocumento, String descripcion, String nombre, String ruta, String hashDocumento) {
		super();
		this.idLote = idLote;
		this.numeroLote = numeroLote;
		this.tipoDocumento = tipoDocumento;
		this.descripcion = descripcion;
		this.nombre = nombre;
		this.ruta = ruta;
		this.hashDocumento = hashDocumento;
	}
	

}
