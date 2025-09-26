package mx.gob.tabasco.sa.anuencia.data.model;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "compuerta")
public class Compuerta extends Nodo {

	@ManyToOne
	@JoinColumn(name = "idcompuertatipo", nullable = false)
	CompuertaTipo compuertaTipo;
}
