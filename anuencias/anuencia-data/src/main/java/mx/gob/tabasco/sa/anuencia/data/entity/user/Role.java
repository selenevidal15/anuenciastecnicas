package mx.gob.tabasco.sa.anuencia.data.entity.user;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity(name="rol")
public class Role {
	@Id
	private Integer id;
    private String codigo;
    private String descripcion;
    private String formatosalida;
    private Boolean activo;
    private Date fecharegistro;
    
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public String getFormatosalida() {
		return formatosalida;
	}
	public void setFormatosalida(String formatosalida) {
		this.formatosalida = formatosalida;
	}
	public Boolean getActivo() {
		return activo;
	}
	public void setActivo(Boolean activo) {
		this.activo = activo;
	}
	public Date getFecharegistro() {
		return fecharegistro;
	}
	public void setFecharegistro(Date fecharegistro) {
		this.fecharegistro = fecharegistro;
	}
}
