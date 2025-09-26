package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.repository.jpa.UserJpa;

@Repository("userRepository")
public interface UserRepository extends JpaRepository<User, Long> , UserJpa{
	User findByUsuario(String username);

	@Query(value = "select * from usuario u where u.nombre || ' ' || u.apellidopaterno || ' ' || u.apellidomaterno ilike %?1%", 
		nativeQuery = true)
	List<User> findByUsuarioCompleto(String username);
}
