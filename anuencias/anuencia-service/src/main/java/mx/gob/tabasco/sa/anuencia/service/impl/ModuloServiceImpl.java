package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import mx.gob.tabasco.sa.anuencia.data.dto.ModuloDto;
import mx.gob.tabasco.sa.anuencia.data.model.Modulo;
import mx.gob.tabasco.sa.anuencia.data.model.Permiso;
import mx.gob.tabasco.sa.anuencia.data.model.Rol;
import mx.gob.tabasco.sa.anuencia.data.repository.ModuloRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PermisoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.RolRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.ModuloMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.ModuloService;

@Service
@Repository("moduloServiceImpl")
@Transactional(readOnly = true)
public class ModuloServiceImpl implements ModuloService {
	@Autowired
	private RolRepository rolRepository;

	@Autowired
	private ModuloRepository moduloRepository;

	@Autowired
	private PermisoRepository permisoRepository;

	private ModuloMapperImpl rolMapperImpl = new ModuloMapperImpl();

	/**
	 * Obtiene los modulo disponibles y en caso de ser edicion los retorna
	 * marcado con un indicador de asignados al rol en cuestion.
	 */
	@Override
	public List<ModuloDto> obtenerModulos(String codigo_rol) {
		List<Modulo> listaModuloDisponibles = moduloRepository.findAll(sortByIdAsc());
		
		List<ModuloDto> listaModuloDto = new ArrayList<ModuloDto>();

		/**
		 * Lista de todos los modulos disponibles en el sistema.
		 */
		if (!CollectionUtils.isEmpty(listaModuloDisponibles)) {
			listaModuloDto = rolMapperImpl.mapModulos(listaModuloDisponibles);
		}

		/**
		 * En caso de ser edicion de un rol accede al siguiente proceso donde se marca las acciones asignadas 
		 * al rol.
		 */
		if (!StringUtils.isEmpty(codigo_rol)) {
			Optional<Rol> rol = rolRepository.findByCodigo(codigo_rol);

			List<Permiso> listaPermisos = permisoRepository.findByRol(rol.get());

			if (!rol.isPresent()) {
				throw new RuntimeException("El Rol " + codigo_rol + " no se encontro.");
			}

			listaModuloDto.forEach(dtoModulo -> {
				if (!CollectionUtils.isEmpty(dtoModulo.getListaAccionDto())) {
					dtoModulo.getListaAccionDto().forEach(accionDto -> {
						listaPermisos.forEach(permiso -> {
							if (dtoModulo.getId().equals(permiso.getModulo().getId())
									&& accionDto.getId().equals(permiso.getAccion().getId())) {
								accionDto.setAsignado(Boolean.TRUE);
							}
						});
					});
				}
			});
		} 

		return   listaModuloDto; 
	}
	
	private Sort sortByIdAsc() {
        return new Sort(Sort.Direction.ASC, "codigo");
    }
}
