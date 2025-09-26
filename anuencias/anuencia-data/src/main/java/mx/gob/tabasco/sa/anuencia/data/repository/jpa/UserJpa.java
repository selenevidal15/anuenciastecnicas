package mx.gob.tabasco.sa.anuencia.data.repository.jpa;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.model.User;

public interface UserJpa {
	 List<User> search(String nombre);
}
