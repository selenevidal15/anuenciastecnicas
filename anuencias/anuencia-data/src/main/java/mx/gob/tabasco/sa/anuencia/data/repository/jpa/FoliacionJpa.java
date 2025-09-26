package mx.gob.tabasco.sa.anuencia.data.repository.jpa;

public interface FoliacionJpa {
	void updateFoliacion(Long id, Long secuencia, String tipo);
}
