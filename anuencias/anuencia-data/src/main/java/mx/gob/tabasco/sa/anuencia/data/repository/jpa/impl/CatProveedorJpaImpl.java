package mx.gob.tabasco.sa.anuencia.data.repository.jpa.impl;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import mx.gob.tabasco.sa.anuencia.data.model.CatProveedores;
import mx.gob.tabasco.sa.anuencia.data.repository.jpa.CatProveedorJpa;

public class CatProveedorJpaImpl implements CatProveedorJpa{
	@PersistenceContext
	private EntityManager entityManager;
	
	@Override
	public List<CatProveedores> search(String textBuscar) {
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<CatProveedores> criteria = builder.createQuery(CatProveedores.class);
		Root<CatProveedores> fromProveedor = criteria.from(CatProveedores.class);

		criteria.select(fromProveedor);

		List<Predicate> predicates = new ArrayList<Predicate>();
		

		Predicate rfc = builder.like(builder.upper(fromProveedor.get("rfc").as(String.class)),
											builder.upper(builder.literal("%" + textBuscar.trim() + "%")));
			
		Predicate nombre = builder.like(builder.upper(fromProveedor.get("nombre").as(String.class)),
					builder.upper(builder.literal("%" + textBuscar.trim() + "%")));
			
			
		predicates.add(builder.or(rfc,nombre));
		

		criteria.where(predicates.toArray(new Predicate[] {}));
		
		return entityManager.createQuery(criteria).getResultList();
	}
	
	public EntityManager getEntityManager() {
		return entityManager;
	}

	public void setEntityManager(EntityManager entityManager) {
		this.entityManager = entityManager;
	}
}
