package mx.gob.tabasco.sa.anuencia.data.repository.jpa.impl;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.repository.jpa.UserJpa;

public class UserJpaImpl implements UserJpa {
	@PersistenceContext
	private EntityManager entityManager;
	
	@Override
	public List<User> search(String nombre) {
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<User> criteria = builder.createQuery(User.class);
		Root<User> fromUser = criteria.from(User.class);

		criteria.select(fromUser);

		List<Predicate> predicates = new ArrayList<Predicate>();
		

		Predicate nombreUsuario = builder.like(builder.upper(fromUser.get("nombreUsuario").as(String.class)),
											builder.upper(builder.literal("%" + nombre.trim() + "%")));
			
		Predicate usuario = builder.like(builder.upper(fromUser.get("usuario").as(String.class)),
					builder.upper(builder.literal("%" + nombre.trim() + "%")));
			
			
		predicates.add(builder.or(nombreUsuario,usuario));
		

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
