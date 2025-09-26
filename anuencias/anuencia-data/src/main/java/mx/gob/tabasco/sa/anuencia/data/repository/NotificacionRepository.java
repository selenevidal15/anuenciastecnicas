package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.gob.tabasco.sa.anuencia.data.model.Notificacion;
import mx.gob.tabasco.sa.anuencia.data.model.User;

@Repository("notificacionRepository")
public interface NotificacionRepository extends JpaRepository<Notificacion, Long> {

	List<Notificacion> findByDestinatario(User usuario);

	List<Notificacion> findByDestinatarioAndFechaLecturaIsNull(User usuario);
	
	List<Notificacion> findByDestinatarioAndFechaRegistroAfter(User usuario, Date fechaUltima);
}
