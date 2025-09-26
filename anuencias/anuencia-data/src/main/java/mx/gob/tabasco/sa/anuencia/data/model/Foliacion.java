package mx.gob.tabasco.sa.anuencia.data.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "foliacion")
public class Foliacion {
	public static final String FOLIO_INTERNO_DICTAMEN = "FOLIO_INTERNO_DICTAMEN";
	public static final String FOLIO_INTERNO_VISTOBUENO = "FOLIO_INTERNO_VISTOBUENO";

	public static final String FOLIO_SOLICITUD_DICTAMEN = "FOLIO_SOLICITUD_DICTAMEN";
	public static final String FOLIO_SOLICITUD_VISTOBUENO = "FOLIO_SOLICITUD_VISTOBUENO";

	public static final String FOLIO_ANUENCIATECNICA = "FOLIO_ANUENCIATECNICA";
	public static final String FOLIO_VISTOBUENO = "FOLIO_VISTOBUENO";

	/**
	 * Identificador unico de la AnuenciaComplemento
	 */
	@Id
	@Column(name = "cve_foliacion")
	private Long id;

	@Column(name = "folio_interno_dictamen")
	private Long folioInternoDictamen;

	@Column(name = "folio_interno_visto_bueno")
	private Long folioInternoVistoBueno;

	@Column(name = "folio_solicitud_dictamen")
	private Long folioSolicitudDictamen;

	@Column(name = "folio_solicitud_visto_bueno")
	private Long folioSolicitudVistoBueno;

	@Column(name = "folio_anuencia_tecnica")
	private Long folioAnuenciaTecnica;

	@Column(name = "folio_visto_bueno")
	private Long folioVistoBueno;
}
