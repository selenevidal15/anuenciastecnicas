package mx.gob.tabasco.sa.anuencia.data.repository.jpa.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacion;
import mx.gob.tabasco.sa.anuencia.data.repository.jpa.AnuenciaObservacionJpa;

public class AnuenciaObservacionJpaImpl implements AnuenciaObservacionJpa {
	@PersistenceContext
	private EntityManager entityManager;

	public Optional<AnuenciaObservacion> obtenerAnuenciaObservacionColumn(Long idColumna, Long idAnuencia,
			Long idAnuenciaLote, Long idAnuenciaDocumento, Long idSubcatDocu, Long idPaquete) {

		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<AnuenciaObservacion> criteria = builder.createQuery(AnuenciaObservacion.class);
		Root<AnuenciaObservacion> fromAnuenciaObservacion = criteria.from(AnuenciaObservacion.class);

		criteria.select(fromAnuenciaObservacion);

		List<Predicate> predicates = new ArrayList<Predicate>();

		predicates.add(builder.equal(fromAnuenciaObservacion.get("tablaColumna").get("id"), idColumna));

		if (idAnuencia != null) {
			predicates.add(builder.equal(fromAnuenciaObservacion.get("anuencia").get("id"), idAnuencia));
		} else if (idAnuenciaLote != null) {
			predicates.add(builder.equal(fromAnuenciaObservacion.get("anuenciaLote").get("id"), idAnuenciaLote));
		} else if (idAnuenciaDocumento != null) {
			predicates.add(
					builder.equal(fromAnuenciaObservacion.get("anuenciaDocumento").get("id"), idAnuenciaDocumento));
		} else if (idSubcatDocu != null) {
			predicates.add(builder.equal(fromAnuenciaObservacion.get("subCatDocumento").get("id"), idSubcatDocu));
		}

		if(idPaquete != null) {
			predicates.add(builder.equal(fromAnuenciaObservacion.get("anuenciaObservacionPaquete").get("id"), idPaquete));
		}else {
			predicates.add(builder.isNull(fromAnuenciaObservacion.get("datoFinal")));
			predicates.add(builder.isNull(fromAnuenciaObservacion.get("justificacion")));
		}
		
		criteria.where(predicates.toArray(new Predicate[] {}));

		return entityManager.createQuery(criteria).getResultList().stream().findFirst();
	}

	public EntityManager getEntityManager() {
		return entityManager;
	}

	public void setEntityManager(EntityManager entityManager) {
		this.entityManager = entityManager;
	}

	@Override
	public int countObservacionesPaquete(Long idPaquete) {
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<AnuenciaObservacion> criteria = builder.createQuery(AnuenciaObservacion.class);
		Root<AnuenciaObservacion> fromAnuenciaObservacion = criteria.from(AnuenciaObservacion.class);

		criteria.select(fromAnuenciaObservacion);

		List<Predicate> predicates = new ArrayList<Predicate>();
		
		predicates.add(builder.equal(fromAnuenciaObservacion.get("anuenciaObservacionPaquete").get("id"), idPaquete));
		
		criteria.where(predicates.toArray(new Predicate[] {}));

		return entityManager.createQuery(criteria).getResultList().size();
	}

	@Override
	public int countObservacionesSinValidar(Long idAnuencia) {
		
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<AnuenciaObservacion> criteria = builder.createQuery(AnuenciaObservacion.class);
		Root<AnuenciaObservacion> fromAnuenciaObservacion = criteria.from(AnuenciaObservacion.class);

		criteria.select(fromAnuenciaObservacion);

		List<Predicate> predicates = new ArrayList<Predicate>();
		

		Predicate solventado = builder.equal(fromAnuenciaObservacion.get("estatusObservacion").get("codigo"), "SOLVENTADA");
		Predicate modficado = builder.equal(fromAnuenciaObservacion.get("estatusObservacion").get("codigo"), "MODIFICADO");

		predicates.add(builder.or(solventado, modficado));
		
		predicates.add(builder.equal(fromAnuenciaObservacion.get("anuencia").get("id"), idAnuencia));
		predicates.add(builder.notEqual(fromAnuenciaObservacion.get("estatusObservacion").get("codigo"), "REOBSERVADO"));
		
		criteria.where(predicates.toArray(new Predicate[] {}));

		return entityManager.createQuery(criteria).getResultList().size();
	}

	@Override
	public List<AnuenciaObservacion> observacionesSinValidar(Long idAnuencia) {
		
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<AnuenciaObservacion> criteria = builder.createQuery(AnuenciaObservacion.class);
		
		Root<AnuenciaObservacion> fromAnuenciaObservacion = criteria.from(AnuenciaObservacion.class);

		criteria.select(fromAnuenciaObservacion);

		List<Predicate> predicates = new ArrayList<Predicate>();
		
		predicates.add(builder.equal(fromAnuenciaObservacion.get("anuencia").get("id"), idAnuencia));
		
		criteria.where(predicates.toArray(new Predicate[] {}));
		
		return entityManager.createQuery(criteria).getResultList();
	}

}
