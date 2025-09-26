package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.model.UsuarioConCopia;

public interface UsuarioConCopiaRepository extends JpaRepository<UsuarioConCopia, Long> {
	List<UsuarioConCopia> findByUsuario(User usuario);
}
