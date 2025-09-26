package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.PeriodoAdministracionDto;
import mx.gob.tabasco.sa.anuencia.data.model.PeriodoAdministracion;
import mx.gob.tabasco.sa.anuencia.data.repository.PeriodoAdministracionRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.PeriodoAdministracionMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.PeriodoAdministracionService;

@Service("periodoAdministracionServiceImpl")
@Transactional(readOnly = true)
public class PeriodoAdministracionServiceImpl implements PeriodoAdministracionService{
	
	@Autowired
	private PeriodoAdministracionRepository periodoAdministracionRepository;
	
	private PeriodoAdministracionMapperImpl periodoAdministracionMapperImpl = new PeriodoAdministracionMapperImpl();
	
	/*
	 * Método para consultar el periodo de la administracion
	 */
	@Override
	@Transactional(readOnly = false)
	public PeriodoAdministracionDto getPeriodoAdministracionById(Long id_periodo_admin) {
		Optional<PeriodoAdministracion> periodoAdministracion = periodoAdministracionRepository.findById(id_periodo_admin);

		return periodoAdministracionMapperImpl.mapPeriodoAdministracion(periodoAdministracion.get());
	}
	
	
	/*
	 * Método para consultar el periodo de la administracion que se encuentra activo para el sistema 
	 */
	@Override
	@Transactional(readOnly = false)
	public PeriodoAdministracionDto getPeriodoAdministracionByActivo() throws Exception {
		
		PeriodoAdministracion periodoAdministracion = new PeriodoAdministracion();
		
		try {
			periodoAdministracion = periodoAdministracionRepository.findByActivo(true);
		} catch (Exception e) {
			
			throw new RuntimeException("Solo se debe tener un periodo de administracion activo "  + e.getMessage());
			
		}
		
		

		return periodoAdministracionMapperImpl.mapPeriodoAdministracion(periodoAdministracion);
	}

}
