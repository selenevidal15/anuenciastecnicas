package mx.gob.tabasco.sa.anuencia.data.repository.jpa;

public interface CommonRepository {
	<E> E update(E entity);
}
