package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import mx.gob.tabasco.sa.anuencia.data.dto.RolDetalleDto;
import mx.gob.tabasco.sa.anuencia.data.dto.RolDto;
import mx.gob.tabasco.sa.anuencia.data.model.Accion;
import mx.gob.tabasco.sa.anuencia.data.model.Modulo;
import mx.gob.tabasco.sa.anuencia.data.model.Permiso;
import mx.gob.tabasco.sa.anuencia.data.model.PermisoPk;
import mx.gob.tabasco.sa.anuencia.data.model.Rol;
import mx.gob.tabasco.sa.anuencia.data.repository.AccionRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.ModuloRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PermisoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.RolRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.RolMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.RolService;

@Service
@Repository("rolServiceImpl")
@Transactional(readOnly = true)
public class RolServiceImpl implements RolService {

	@Autowired
	private RolRepository rolRepository;

	@Autowired
	private ModuloRepository moduloRepository;

	@Autowired
	private AccionRepository accionRepository;

	@Autowired
	private PermisoRepository permisoRepository;

	private RolMapperImpl rolMapperImpl = new RolMapperImpl();

	@Override
	@Transactional(readOnly = false)
	public RolDto guardarRol(RolDetalleDto detalleDto) {
		Rol saveRol = this.convertToEntity(detalleDto);
		Rol resultaProcess = rolRepository.save(saveRol);

		if (!CollectionUtils.isEmpty(detalleDto.getListaPermisos())) {
			this.asignaPermisosRol(detalleDto, resultaProcess);
		}

		return rolMapperImpl.mapRol(resultaProcess);
	}

	@Override
	@Transactional
	public RolDto actualizarRol(RolDetalleDto detalleDto, Long id_rol) {
		Optional<Rol> rol = rolRepository.findById(id_rol);

		if (!rol.isPresent()) {
			throw new RuntimeException("Rol- " + id_rol + " no se encontro.");
		}

		Rol rolSaveOrUpdate = this.convertToEntity(detalleDto);
		
		if (!CollectionUtils.isEmpty(rol.get().getUsuarios())) {
			rolSaveOrUpdate.setCodigo(rol.get().getCodigo());
		}
		
		rolSaveOrUpdate.setUsuarios(rol.get().getUsuarios());

		rolRepository.save(rolSaveOrUpdate);

		List<Permiso> listaPermisos = permisoRepository.findByRol(rol.get());

		if (!CollectionUtils.isEmpty(detalleDto.getListaPermisos())) {

			listaPermisos.forEach(data -> {
				PermisoPk permisoEliminar = new PermisoPk();
				permisoEliminar.setAccion(data.getAccion());
				permisoEliminar.setModulo(data.getModulo());
				permisoEliminar.setIdrol(data.getRol());

				Permiso permiso = new Permiso();
				permiso.setAccion(data.getAccion());
				permiso.setModulo(data.getModulo());
				permiso.setRol(data.getRol());
				permiso.setId(permisoEliminar);

				permisoRepository.delete(permiso);
			});

			this.asignaPermisosRol(detalleDto, rol.get());
		}

		return rolMapperImpl.mapRol(rolSaveOrUpdate);
	}

	@Override
	@Transactional
	public RolDto activaDesactivaRol(Long id_rol, Boolean estado_cambio) {
		Optional<Rol> rol = rolRepository.findById(id_rol);

		if (!CollectionUtils.isEmpty(rol.get().getUsuarios())) {
			throw new RuntimeException("No se puede cambiar el estatus, debido a que el rol: "
					+ rol.get().getFormatosalida() + "  tiene usuarios asignados.");
		}

		if (estado_cambio) {
			rol.get().setActivo(Boolean.TRUE);
		} else {
			rol.get().setActivo(Boolean.FALSE);
		}

		rolRepository.save(rol.get());

		return rolMapperImpl.mapRol(rol.get());
	}

	@Transactional
	private Rol convertToEntity(RolDetalleDto detalleDto) {

		if (CollectionUtils.isEmpty(detalleDto.getListaPermisos())) {
			throw new RuntimeException("No se asignaron permisos al rol");
		}

		if (StringUtils.isEmpty(detalleDto.getRolDto().getCodigo())) {
			throw new RuntimeException("No se obtuvo el codigo del rol.");
		}

		Rol rol = rolMapperImpl.populateRol(detalleDto.getRolDto());

		return rol;
	};

	/**
	 * Asignaciones de permiso a un rol.save or update.
	 * 
	 * @param detalleDto
	 * @param rol
	 */
	@Transactional
	private void asignaPermisosRol(RolDetalleDto detalleDto, Rol rol) {

		if (CollectionUtils.isEmpty(detalleDto.getListaPermisos())) {
			throw new RuntimeException("No se asignaron permisos al rol.");
		}

		if (StringUtils.isEmpty(detalleDto.getRolDto().getCodigo())) {
			throw new RuntimeException("No se obtuvo el codigo del rol.");
		}

		detalleDto.getListaPermisos().forEach(data -> {
			Optional<Modulo> modulo = moduloRepository.findById(data.getIdModulo());
			Optional<Accion> accion = accionRepository.findById(data.getIdAccion());

			PermisoPk permisoPk = new PermisoPk();
			permisoPk.setAccion(accion.get());
			permisoPk.setModulo(modulo.get());
			permisoPk.setIdrol(rol);

			Permiso permiso = new Permiso();
			permiso.setId(permisoPk);
			permiso.setAccion(accion.get());
			permiso.setModulo(modulo.get());
			permiso.setRol(rol);

			/**
			 * Guardado de permisos,modulo,accion asociados al rol.
			 */
			permisoRepository.save(permiso);

		});
	}

	@Override
	public List<RolDto> obtenerRoles() {
		List<Rol> listRoles = rolRepository.findAll(sortByIdAsc());

		return rolMapperImpl.mapRoles(listRoles);
	}

	@Override
	public RolDto getRol(Long id_rol) {

		Optional<Rol> rol = rolRepository.findById(id_rol);

		return rolMapperImpl.mapRol(rol.get());
	};
	
	private Sort sortByIdAsc() {
        return new Sort(Sort.Direction.ASC, "codigo");
    }

	@Override
	@Transactional
	public RolDto eliminarRol(Long id_rol) {
		Optional<Rol> rol = rolRepository.findById(id_rol);
		
		if (!rol.isPresent()) {
			throw new RuntimeException("Rol- " + id_rol + " no se encontro.");
		}
		
		if (!CollectionUtils.isEmpty(rol.get().getUsuarios())) {
			throw new RuntimeException("No se puede eliminar el rol: "
					+ rol.get().getFormatosalida() + "  por que ya tiene usuarios asignados.");
		}
		
		List<Permiso> listaPermisos = permisoRepository.findByRol(rol.get());
		
		listaPermisos.forEach(data -> {
			PermisoPk permisoEliminar = new PermisoPk();
			permisoEliminar.setAccion(data.getAccion());
			permisoEliminar.setModulo(data.getModulo());
			permisoEliminar.setIdrol(data.getRol());

			Permiso permiso = new Permiso();
			permiso.setAccion(data.getAccion());
			permiso.setModulo(data.getModulo());
			permiso.setRol(data.getRol());
			permiso.setId(permisoEliminar);

			permisoRepository.delete(permiso);
		});
		
		rolRepository.delete(rol.get());
		
		return rolMapperImpl.mapRol(rol.get());
	}
}
