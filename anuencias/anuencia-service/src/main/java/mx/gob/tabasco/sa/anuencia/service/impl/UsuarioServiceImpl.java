package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import mx.gob.tabasco.sa.anuencia.data.dto.ModuloAgrupacionDetalleDto;
import mx.gob.tabasco.sa.anuencia.data.dto.UserDto;
import mx.gob.tabasco.sa.anuencia.data.dto.UserGrant;
import mx.gob.tabasco.sa.anuencia.data.dto.UserRolDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoAreaAdministrativa;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoEntidades;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.data.model.Modulo;
import mx.gob.tabasco.sa.anuencia.data.model.ModuloAgrupacion;
import mx.gob.tabasco.sa.anuencia.data.model.Municipio;
import mx.gob.tabasco.sa.anuencia.data.model.Permiso;
import mx.gob.tabasco.sa.anuencia.data.model.Rol;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.repository.CatAreaAdminRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoEntidadesRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoImagenesRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.MunicipioRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PermisoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.RolRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.UserRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.ModuloAgrupadorMapperImpl;
import mx.gob.tabasco.sa.anuencia.mapper.impl.RolMapperImpl;
import mx.gob.tabasco.sa.anuencia.mapper.impl.UsuarioMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.UsuarioService;

@Service
@Repository("usuarioServiceImpl")
@Transactional(readOnly = true)
public class UsuarioServiceImpl implements UsuarioService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private RolRepository rolRepository;

	@Autowired
	private PermisoRepository permisoRepository;

	@Autowired
	private MunicipioRepository municipioRepository;

	@Autowired
	CatAreaAdminRepository catAreaAdministrativa;

	@Autowired
	CatalogoEntidadesRepository catalogoEntidadesRepository;
	
	@Autowired
	CatalogoImagenesRepository catalogoImagenesRepository;

	private UsuarioMapperImpl usuarioMapperImpl = new UsuarioMapperImpl();

	private ModuloAgrupadorMapperImpl moduloAgrupadorMapperImpl = new ModuloAgrupadorMapperImpl();

	private RolMapperImpl rolMapperImpl = new RolMapperImpl();

	public List<UserDto> getUserAll() {
		List<User> usuarios = userRepository.findAll();

		return usuarioMapperImpl.getListaUsuarios(usuarios);
	}

	@Override
	public UserDto getUsuario(Long idUsuario) {

		Optional<User> usuarioResponse = userRepository.findById(idUsuario);

		if (!usuarioResponse.isPresent()) {
			throw new RuntimeException("El id del usuario " + idUsuario + " no se encontro.");
		}

		return usuarioMapperImpl.mapUsuario(usuarioResponse.get());
	}

	@Override
	@Transactional
	public UserDto agregarUsuario(UserDto userDto) {

		User saveOrUpdate = this.convertirEntidadSaveOrUpdate(userDto);

		/**
		 * Se encripta la contraseña ingresada por el usuario.
		 */
		saveOrUpdate.setPassword(new BCryptPasswordEncoder(10).encode(saveOrUpdate.getPassword()));

		User usuario = userRepository.save(saveOrUpdate);

		UserDto userDtoReturn = usuarioMapperImpl.mapUsuario(usuario);

		return userDtoReturn;
	}

	@Override
	@Transactional
	public UserDto actualizarUsuario(UserDto userDto) {

		if (userDto.getId() == null) {
			throw new RuntimeException("El id del usuario " + userDto.getNombreUsuario() + " no se encontro.");
		}

		User saveOrUpdate = this.convertirEntidadSaveOrUpdate(userDto);
		User usuario = userRepository.save(saveOrUpdate);

		UserDto userDtoReturn = usuarioMapperImpl.mapUsuario(usuario);

		return userDtoReturn;
	}
	
	@Override
	@Transactional
	public UserDto noPreguntar(Long idUsuario, String medioContacto) {		
		Optional<User> usuarioUpdate = userRepository.findById(idUsuario);
		
		if (!usuarioUpdate.isPresent()) {
			throw new RuntimeException("El usuario con id:" + idUsuario + "No se encontro.");
		}				
		
		if (medioContacto.equalsIgnoreCase("SMS"))
			usuarioUpdate.get().setNoPreguntarTelefono(true);
		if (medioContacto.equalsIgnoreCase("EMAIL1"))
			usuarioUpdate.get().setNoPreguntarCorreoInstitucional(true);
		if (medioContacto.equalsIgnoreCase("EMAIL2"))
			usuarioUpdate.get().setNoPreguntarCorreo(true);
		
		User userCambio = userRepository.save(usuarioUpdate.get());

		UserDto userDtoReturn = usuarioMapperImpl.mapUsuario(userCambio);

		return userDtoReturn;
	}
	

	@Override
	@Transactional
	public UserDto actualizarContrasena(Long idUsuario, String contrasenaNueva) {

		Optional<User> usuarioUpdateContrasena = userRepository.findById(idUsuario);

		if (StringUtils.isEmpty(contrasenaNueva)) {
			throw new RuntimeException("No se obtuvo la contraseña nueva.");
		}

		if (!usuarioUpdateContrasena.isPresent()) {
			throw new RuntimeException("El usuario con id:" + idUsuario + "No se encontro.");
		}
		
		BCryptPasswordEncoder pass1 = new BCryptPasswordEncoder();	       
		usuarioUpdateContrasena.get().setPassword(new BCryptPasswordEncoder(10).encode(contrasenaNueva));
		
		User userCambioPass = userRepository.save(usuarioUpdateContrasena.get());
		
		UserDto userDtoReturn = usuarioMapperImpl.mapUsuario(userCambioPass);

		return userDtoReturn;
	}

	@Transactional
	private User convertirEntidadSaveOrUpdate(UserDto userDto) {
		List<Rol> rolList = new ArrayList<Rol>();
		Optional<CatalogoAreaAdministrativa> unidadAdministrativa = null;
		Optional<Municipio> municipio = null;
		Optional<CatalogoEntidades> catalogoEntidades = null;
		Optional<CatalogoImagenes> catalogoImagenes = null;
		User usuarioConsulta;

		if (CollectionUtils.isEmpty(userDto.getRoles())) {
			throw new RuntimeException("El usuario debe de tener al menos un rol.");
		}

		if (userDto.getUsuario() == null) {
			throw new RuntimeException("El usuario es un dato requerido.");
		}

		if (userDto.getPassword() == null) {
			throw new RuntimeException("El password es un dato requerido.");
		}

		usuarioConsulta = userRepository.findByUsuario(userDto.getUsuario());

		if (usuarioConsulta != null && userDto.getId() == null) {
			throw new RuntimeException("El usuario " + userDto.getUsuario() + " ya existe en el sistema.");
		}

		if (userDto.getCatalogoAreaAdministrativaDto() != null) {
			unidadAdministrativa = catAreaAdministrativa.findById(userDto.getCatalogoAreaAdministrativaDto().getId());
		}

		if (userDto.getMunicipioDto() != null) {
			municipio = municipioRepository.findById(userDto.getMunicipioDto().getId());
		}

		if (userDto.getCatalogoEntidadesDto() != null) {
			catalogoEntidades = catalogoEntidadesRepository.findById(userDto.getCatalogoEntidadesDto().getId());
		}
		
		if (userDto.getImagen() != null) {
			catalogoImagenes = catalogoImagenesRepository.findById(userDto.getImagen().getId());
		}
		
		
		if (!usuarioConsulta.getTelefono().isEmpty()) {			
			//si el numero de telefono cambia
			if (!usuarioConsulta.getTelefono().equalsIgnoreCase(userDto.getTelefono())) {				
				userDto.setTelefonoVerificado(false);
				userDto.setNoPreguntarTelefono(false);
			}
		}
		
		if(!usuarioConsulta.getCorreoinstitucional().isEmpty()) {
			if(!usuarioConsulta.getCorreoinstitucional().equalsIgnoreCase(userDto.getCorreoinstitucional())) {
				userDto.setCorreoInstitucionalVerificado(false);
				userDto.setNoPreguntarCorreoInstitucional(false);
			}
		}
		
		
		if(!usuarioConsulta.getCorreo().isEmpty()) {
			if(!usuarioConsulta.getCorreo().equalsIgnoreCase(userDto.getCorreo())) {
				userDto.setCorreoVerificado(false);
				userDto.setNoPreguntarCorreo(false);
			}
		}

		if (!CollectionUtils.isEmpty(userDto.getRoles())) {

			rolList.addAll(userDto.getRoles().stream().map(rol -> {
				Optional<Rol> rolCOnsulta = rolRepository.findByCodigo(rol.getCodigo());

				return rolCOnsulta.get();
			}).collect(Collectors.toList()));
		}

		User usuarioSaveOrUpdate = usuarioMapperImpl.populateUsuario(userDto,
				unidadAdministrativa != null ? unidadAdministrativa.get() : null, rolList,
				municipio != null ? municipio.get() : null, catalogoEntidades != null ? catalogoEntidades.get() : null, 
				catalogoImagenes != null ? catalogoImagenes.get() : null );

		return usuarioSaveOrUpdate;
	}

	@Override
	public UserRolDto obtenerRolesUsuario(String username) {
		User usuarioConsulta;
		UserRolDto objUserRolTranferencia = new UserRolDto();

		List<Rol> rolesDisponibles = rolRepository.findByActivo(Boolean.TRUE);

		if (!StringUtils.isEmpty(username)) {
			usuarioConsulta = userRepository.findByUsuario(username);

			if (usuarioConsulta == null) {
				throw new RuntimeException("No se obtuvo el usuario.");
			}

			List<Rol> listRolSinAsignar = new ArrayList<Rol>();

			rolesDisponibles.forEach(data -> {
				Optional<Rol> rolFilter = usuarioConsulta.getRol().stream()
						.filter(v -> ((Long) data.getId()).equals(v.getId())).findFirst();

				if (!rolFilter.isPresent()) {
					listRolSinAsignar.add(data);
				}
			});

			if (!CollectionUtils.isEmpty(listRolSinAsignar)) {
				objUserRolTranferencia.setRolesDisponibles(rolMapperImpl.mapRoles(listRolSinAsignar));
			}

			objUserRolTranferencia.setRolesAsignados(rolMapperImpl.mapRoles(usuarioConsulta.getRol()));
		} else {
			objUserRolTranferencia.setRolesDisponibles(rolMapperImpl.mapRoles(rolesDisponibles));
		}

		return objUserRolTranferencia;
	}

	/**
	 * Filtra y elimina las entidades repetidas por un atributo de la misma entidad.
	 */
	private static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
		Map<Object, Boolean> seen = new ConcurrentHashMap<>();
		return t -> seen.putIfAbsent(keyExtractor.apply(t), Boolean.TRUE) == null;
	}

	/**
	 * Método para crear el menú del usuario.
	 * 
	 * @author Efraín González
	 * @param usuario
	 *            quien esta accediendo a la aplicación
	 * @return Menú de la aplicación
	 */
	@Override
	public List<ModuloAgrupacionDetalleDto> getMenu(String usuario) {
		List<ModuloAgrupacion> agrupaciones = new ArrayList<>();
		List<ModuloAgrupacionDetalleDto> menu = new ArrayList<>();

		final List<Modulo> modulos = getPermiso(usuario).stream().map(permiso -> permiso.getModulo())
				.collect(Collectors.toList());

		agrupaciones = modulos.stream().map(modulo -> modulo.getModuloAgrupacion()).collect(Collectors.toList())
				.stream().filter(distinctByKey(ModuloAgrupacion::getId)).collect(Collectors.toList());
		// falta ordnar la lista de roles por id :)

		agrupaciones.forEach(moduloAgrupacion -> {
			Set<Modulo> moduloFiltrado = new HashSet<>();

			moduloAgrupacion.getModulos().forEach(modulo -> {
				if (modulo.getModuloAgrupacion().getId() == moduloAgrupacion.getId()) {
					moduloFiltrado.add(modulo);
				}
			});

			moduloAgrupacion.setModulos(moduloFiltrado);
		});

		menu.addAll(moduloAgrupadorMapperImpl.mapModuloAgrupadorList(agrupaciones));

		return menu;
	}

	@Transactional
	public Set<Permiso> getPermiso(String usuario) {
		Set<Permiso> permisos = new HashSet<>();

		User usuarioConsulta = userRepository.findByUsuario(usuario);
		if (usuarioConsulta != null) {
			for (Rol rol : usuarioConsulta.getRol()) {
				List<Permiso> permisosByRol = permisoRepository.findByRol(rol);

				if (permisosByRol != null && !permisosByRol.isEmpty()) {
					permisos.addAll(permisosByRol);
				}
			}

		}

		return permisos;
	}

	@Override
	public List<UserGrant> obtenerPermisosUsuario(String usuarioNombre) {
		// TODO Auto-generated method stub
		List<UserGrant> userGrants = rolMapperImpl.mapPermisosUsuario(this.getPermiso(usuarioNombre));

		return userGrants;
	}

	@Override
	public void getrecursivo(List<CatalogoAreaAdministrativa> lista) {

		Integer nivel = 0;// when 0 = padre

		lista.forEach(cat -> {
			System.out.println(cat.getDescripcion());
		});

	}

	@Override
	public List<UserDto> search(String nombre) {
		return usuarioMapperImpl.getListaUsuarios(userRepository.search(nombre));
	}
	
	@Override
	public List<UserDto> searchByUsuarioCompleto(String username) {
		return usuarioMapperImpl.getListaUsuarios(userRepository.findByUsuarioCompleto(username));
	}

	@Override
	public UserDto buscarUsuario(String usuario) {
		UserDto userDto = null;
		User findUsuario = userRepository.findByUsuario(usuario);
		
		if (findUsuario != null) {
			userDto = usuarioMapperImpl.getUsuarioByUsuario(findUsuario);
		}
		else {
			throw new RuntimeException("El usuario proporcionado no se encuentra registrado => " + usuario);
		}
		
		return userDto;		
	}
		

	@Override
	@Transactional
	public UserDto activaDesactivarUsuario(Long id_usuario, Boolean estado_cambio) {
		Optional<User> usuario = userRepository.findById(id_usuario);

		if (estado_cambio) {
			usuario.get().setActivo(Boolean.TRUE);
		} else {
			usuario.get().setActivo(Boolean.FALSE);
		}

		userRepository.save(usuario.get());

		return usuarioMapperImpl.mapUsuario(usuario.get());
	}
	
	@Override
	@Transactional
	public UserDto eliminarImagen(Long id) {
		
		UserDto userDto = this.getUsuario(id);
		userDto.setImagen(null);
		
		return this.actualizarUsuario(userDto);
	}
}
