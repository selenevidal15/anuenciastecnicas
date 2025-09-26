package mx.gob.tabasco.sa.anuencia.data.repository.jpa.impl;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import mx.gob.tabasco.sa.anuencia.data.repository.jpa.CommonRepository;

/*Repositorio generico para la actualizacion de todas las entidades*/
public class CommonRepositoryImpl implements CommonRepository {
	@PersistenceContext
	private EntityManager entityManager;

	@Override
	public <E> E update(E entity) {
		// TODO Auto-generated method stub
		return entityManager.merge(entity);
	}
	
	public EntityManager getEntityManager() {
		return entityManager;
	}

	public void setEntityManager(EntityManager entityManager) {
		this.entityManager = entityManager;
	}

}
