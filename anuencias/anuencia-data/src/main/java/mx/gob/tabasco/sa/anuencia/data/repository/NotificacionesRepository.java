package mx.gob.tabasco.sa.anuencia.data.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import mx.gob.tabasco.sa.anuencia.data.model.Notificaciones;

@Repository("adminNotificacionesRepository")
public interface NotificacionesRepository extends JpaRepository<Notificaciones,Long>{
	
	List<Notificaciones> findByFechaInicioLessThanAndFechaFinGreaterThanEqualAndActivo(Date hoy, Date hoy2, Boolean activo);	

}
