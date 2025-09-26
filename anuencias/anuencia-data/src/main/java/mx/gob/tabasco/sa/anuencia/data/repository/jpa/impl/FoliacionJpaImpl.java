package mx.gob.tabasco.sa.anuencia.data.repository.jpa.impl;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaUpdate;
import javax.persistence.criteria.Root;

import static mx.gob.tabasco.sa.anuencia.data.model.Foliacion.FOLIO_INTERNO_DICTAMEN;
import static mx.gob.tabasco.sa.anuencia.data.model.Foliacion.FOLIO_INTERNO_VISTOBUENO;
import static mx.gob.tabasco.sa.anuencia.data.model.Foliacion.FOLIO_SOLICITUD_DICTAMEN;
import static mx.gob.tabasco.sa.anuencia.data.model.Foliacion.FOLIO_SOLICITUD_VISTOBUENO;
import static mx.gob.tabasco.sa.anuencia.data.model.Foliacion.FOLIO_ANUENCIATECNICA;
import static mx.gob.tabasco.sa.anuencia.data.model.Foliacion.FOLIO_VISTOBUENO;

import mx.gob.tabasco.sa.anuencia.data.model.Foliacion;
import mx.gob.tabasco.sa.anuencia.data.repository.jpa.FoliacionJpa;

public class FoliacionJpaImpl implements FoliacionJpa {
	@PersistenceContext
	private EntityManager entityManager;

	@Override
	public void updateFoliacion(Long id, Long secuenciaUpdate, String tipo) {
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();

		CriteriaUpdate<Foliacion> criteria = builder.createCriteriaUpdate(Foliacion.class);

		Root<Foliacion> root = criteria.from(Foliacion.class);

		if (tipo.equals(FOLIO_INTERNO_DICTAMEN)) {
			criteria.set(root.get("folioInternoDictamen"), secuenciaUpdate);

		} else if (tipo.equals(FOLIO_INTERNO_VISTOBUENO)) {
			criteria.set(root.get("folioInternoVistoBueno"), secuenciaUpdate);

		} else if (tipo.equals(FOLIO_SOLICITUD_DICTAMEN)) {
			criteria.set(root.get("folioSolicitudDictamen"), secuenciaUpdate);

		} else if (tipo.equals(FOLIO_SOLICITUD_VISTOBUENO)) {
			criteria.set(root.get("folioSolicitudVistoBueno"), secuenciaUpdate);

		} else if (tipo.equals(FOLIO_ANUENCIATECNICA)) {
			criteria.set(root.get("folioAnuenciaTecnica"), secuenciaUpdate);

		} else if (tipo.equals(FOLIO_VISTOBUENO)) {
			criteria.set(root.get("folioVistoBueno"), secuenciaUpdate);
		}

		criteria.where(builder.equal(root.get("id"), id));

		entityManager.createQuery(criteria).executeUpdate();
	}

}
