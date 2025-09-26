package mx.gob.tabasco.sa.anuencia.data.repository.jpa.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoAreaAdministrativa;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoEntidades;
import mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia;
import mx.gob.tabasco.sa.anuencia.data.model.TipoAnuencia;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.repository.jpa.AnuenciaJpa;

public class AnuenciaJpaImpl implements AnuenciaJpa {
	@PersistenceContext
	private EntityManager entityManager;

	@Override
	public List<Anuencia> search(Date fechaInicio, Date fechaFin, Long numero, String folio, EstatusAnuencia estatus,
			TipoAnuencia tipo, CatalogoEntidades entidad, User usuarioSolicitante,
			CatalogoAreaAdministrativa areaAdministrativa, String descripcion, String justificacion,
			BigDecimal montoInicial, BigDecimal montoFinal, Boolean isSolicitante) {
		// TODO Auto-generated method stub
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<Anuencia> criteria = builder.createQuery(Anuencia.class);
		Root<Anuencia> fromAnuencia = criteria.from(Anuencia.class);

		criteria.select(fromAnuencia);

		List<Predicate> predicates = new ArrayList<Predicate>();

		if (folio != null && folio != "") {
			predicates.add(builder.equal(fromAnuencia.get("numeroOficioRespuestaAnuencia"), folio));
		} else if (numero != null) {
			predicates.add(builder.equal(fromAnuencia.get("id"), numero));
		} else {
			if (estatus != null ) {
				predicates.add(builder.equal(fromAnuencia.get("estatusAnuencia"), estatus));
			}else {
				predicates.add(builder.isNotNull(fromAnuencia.get("estatusAnuencia")));
			}
			
			if (tipo != null) {
				predicates.add(builder.equal(fromAnuencia.get("tipoAnuencia"), tipo));
			}else {
				predicates.add(builder.isNotNull(fromAnuencia.get("tipoAnuencia")));
			}

			if (entidad != null) {
				predicates.add(builder.equal(fromAnuencia.get("catalogoEntidade"), entidad));
			} else {
				predicates.add(builder.isNotNull(fromAnuencia.get("catalogoEntidade")));
			}

			if (usuarioSolicitante != null) {
				predicates.add(builder.equal(fromAnuencia.get("usuarioSolicitante"), usuarioSolicitante));
			} else {
				predicates.add(builder.isNotNull(fromAnuencia.get("usuarioSolicitante")));
			}

			if (areaAdministrativa != null) {
				predicates.add(builder.equal(fromAnuencia.get("catalogoAreaAdministrativa"), areaAdministrativa));
			}else {
				predicates.add(builder.isNotNull(fromAnuencia.get("catalogoAreaAdministrativa")));
			}

			if (descripcion != null) {
				Predicate descripcionAnuencia = builder.like(
						builder.upper(fromAnuencia.get("descripcion").as(String.class)),
						builder.upper(builder.literal("%" + descripcion + "%")));

				predicates.add(descripcionAnuencia);
			}

			if (justificacion != null) {
				Predicate justificacionAnuencia = builder.like(
						builder.upper(fromAnuencia.get("justificacion").as(String.class)),
						builder.upper(builder.literal("%" + justificacion + "%")));

				predicates.add(justificacionAnuencia);
			}

			if (fechaInicio != null && fechaFin != null) {
				Calendar cal = Calendar.getInstance();

				cal.setTime(fechaInicio);
				cal.set(Calendar.HOUR_OF_DAY, 0);
				cal.set(Calendar.MINUTE, 0);
				cal.set(Calendar.SECOND, 0);

				fechaInicio = cal.getTime();

				cal.setTime(fechaFin);

				cal.set(Calendar.HOUR_OF_DAY, 23);
				cal.set(Calendar.MINUTE, 59);
				cal.set(Calendar.SECOND, 59);

				fechaFin = cal.getTime();
				predicates.add(builder.greaterThanOrEqualTo(fromAnuencia.get("fechaSolicitud"), fechaInicio));
				predicates.add(builder.lessThanOrEqualTo(fromAnuencia.get("fechaSolicitud"), fechaFin));
			}

			if (montoInicial != null && montoFinal != null) {
				predicates.add(builder.greaterThanOrEqualTo(fromAnuencia.get("montoTotalAnuencia"), montoInicial));
				predicates.add(builder.lessThanOrEqualTo(fromAnuencia.get("montoTotalAnuencia"), montoFinal));
			}
		}
		
		if(isSolicitante) {
			predicates.add(builder.equal(fromAnuencia.get("catalogoEntidade"), entidad));
			
			predicates.add(builder.equal(fromAnuencia.get("catalogoAreaAdministrativa"), areaAdministrativa));
			
		}

		criteria.where(predicates.toArray(new Predicate[] {}));

		return entityManager.createQuery(criteria).getResultList();
	}

	public EntityManager getEntityManager() {
		return entityManager;
	}

	public void setEntityManager(EntityManager entityManager) {
		this.entityManager = entityManager;
	}

	@Override
	public Integer countFolio(CatalogoEntidades entidadSolicitante, TipoAnuencia tipoAnuencia) {

		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<Anuencia> criteria = builder.createQuery(Anuencia.class);
		Root<Anuencia> fromAnuencia = criteria.from(Anuencia.class);

		criteria.select(fromAnuencia);

		List<Predicate> predicates = new ArrayList<Predicate>();

		predicates.add(builder.isNotNull(fromAnuencia.get("numeroOficioRespuestaAnuencia")));

		predicates.add(builder.equal(fromAnuencia.get("catalogoEntidade"), entidadSolicitante));

		predicates.add(builder.equal(fromAnuencia.get("tipoAnuencia"), tipoAnuencia));

		Date fechaInicio = new Date();
		Date fechaFin = new Date();
		
		Calendar calIni = Calendar.getInstance();
		calIni.setTime(fechaInicio);
		calIni.set(Calendar.MONTH,0);
		calIni.set(Calendar.DAY_OF_MONTH,1);
		calIni.set(Calendar.HOUR_OF_DAY, 0);
		calIni.set(Calendar.MINUTE, 0);
		calIni.set(Calendar.SECOND, 0);

		fechaInicio = calIni.getTime();
		
		Calendar calFin = Calendar.getInstance();
		calFin.setTime(fechaFin);
		calFin.set(Calendar.MONTH,11);
		calFin.set(Calendar.DAY_OF_MONTH,31);
		calFin.set(Calendar.HOUR_OF_DAY, 23);
		calFin.set(Calendar.MINUTE, 59);
		calFin.set(Calendar.SECOND, 59);
		
		fechaFin = calFin.getTime();

		predicates.add(builder.greaterThanOrEqualTo(fromAnuencia.get("fechaAutorizacionAnuencia"), fechaInicio));
		predicates.add(builder.lessThanOrEqualTo(fromAnuencia.get("fechaAutorizacionAnuencia"), fechaFin));
		
		criteria.where(predicates.toArray(new Predicate[] {}));
		
		return entityManager.createQuery(criteria).getResultList().size();
	}
	
	@Override
	public Optional <Anuencia> consultarAnuencia(EstatusAnuencia estatus, Long numeroAnuencia, String numeroRequisicion) {

		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<Anuencia> criteria = builder.createQuery(Anuencia.class);
		Root<Anuencia> fromAnuencia = criteria.from(Anuencia.class);

		criteria.select(fromAnuencia);

		List<Predicate> predicates = new ArrayList<Predicate>();

		/*if (estatus != null ) {
			predicates.add(builder.equal(fromAnuencia.get("estatusAnuencia"), estatus));
		}*/

		if (numeroAnuencia != null) {
			predicates.add(builder.equal(fromAnuencia.get("id"), numeroAnuencia));
		}
		
		
//		if (numeroRequisicion != null && numeroRequisicion != "") {
//			predicates.add(builder.equal(fromAnuencia.get("numeroRequisicion"), numeroRequisicion));
//		}
		
//		Predicate usuario = builder.like(builder.upper(fromUser.get("usuario").as(String.class)),
//				builder.upper(builder.literal("%" + nombre.trim() + "%")));


		if (numeroRequisicion != null && numeroRequisicion != "") {
			Predicate numeroRequisicionAnuencia = builder.like(
					builder.upper(fromAnuencia.get("numeroRequisicion").as(String.class)),
					builder.upper(builder.literal(numeroRequisicion.trim())));

			predicates.add(numeroRequisicionAnuencia);
		}

		criteria.where(predicates.toArray(new Predicate[] {}));

		return entityManager.createQuery(criteria).getResultList().stream().findFirst();
		
	}

}
