package mx.gob.tabasco.sa.anuencia.service.test.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Pattern;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.ModuloAgrupacionDetalleDto;
import mx.gob.tabasco.sa.anuencia.data.dto.RolDto;
import mx.gob.tabasco.sa.anuencia.data.dto.UserDto;
import mx.gob.tabasco.sa.anuencia.data.dto.UserRolDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoAreaAdministrativa;
import mx.gob.tabasco.sa.anuencia.data.model.Permiso;
import mx.gob.tabasco.sa.anuencia.data.model.PermisoPk;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaOficio;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaOficioRespuestaConCopia;
import mx.gob.tabasco.sa.anuencia.data.model.Rol;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.repository.PlantillaOficioRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PlantillaOficioRespuestaConCopiaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.RolRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.UserRepository;
import mx.gob.tabasco.sa.anuencia.service.impl.UsuarioServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.test.repository.JpaConfigurationTest;

@Transactional
@RunWith(SpringRunner.class)
@ContextConfiguration(classes = { JpaConfigurationTest.class, UsuarioServiceImpl.class })
public class UserRepositoryTest {

	/**
	 * Servicio a testear
	 */
	@Autowired
	UsuarioServiceImpl impl = new UsuarioServiceImpl();

	@Autowired
	private RolRepository rolRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	PlantillaOficioRespuestaConCopiaRepository plantillaRepository;

	@Autowired
	PlantillaOficioRepository plantillaOficioRepository;

	@Test
	public void geConCopias() {
		String cadenaConCopia = "";

		Optional<PlantillaOficio> plantillaOficio = this.plantillaOficioRepository.findById(2l);

		List<PlantillaOficioRespuestaConCopia> plantillas = this.plantillaRepository
				.findByPlantillaOficioOrderByOrdenAsc(plantillaOficio.get());
		List<PlantillaOficioRespuestaConCopia> listaConCopia = new ArrayList<PlantillaOficioRespuestaConCopia>();

		
		for (PlantillaOficioRespuestaConCopia data : plantillas) {
			cadenaConCopia += "||" +"#"+   data.getTitulo() +"#"+  data.getNombreCompleto() +"#"+  data.getCargo()+"#"+ "||";
		}

		String[] cadenaSplitRow = cadenaConCopia.split(Pattern.quote("||".trim()));

		for (String splitCadena : cadenaSplitRow) {
			PlantillaOficioRespuestaConCopia obj = new PlantillaOficioRespuestaConCopia();
			
			if(splitCadena.length() > 2) {
				String[] splitResult = null;
				splitResult = splitCadena.split(Pattern.quote("#".trim()));
				
				if(splitResult.length > 2) {
					obj.setTitulo(splitResult[1]);
					obj.setNombreCompleto(splitResult[2]);
					obj.setCargo(splitResult[3]);
				}
				
				listaConCopia.add(obj);
			}
		}
	}

	@Test
	public void getFormatDateString() {
		String fecha = new SimpleDateFormat("dd 'de' MMMM 'del' yyyy").format(new Date());
		
		System.out.println("La fecha formateeada es:  "+fecha);
	}
	@Test
	public void getUser() {
		User user = userRepository.findByUsuario("sistema");
		UserDto userDTO = impl.getUsuario(user.getId());
		assertNotNull(userDTO);
		assertEquals("sistema", userDTO.getUsuario());
	}

	@Test
	public void crearUsuario() {
		List<Rol> rol = rolRepository.findAll();

		RolDto rolDto = new RolDto();
		BeanUtils.copyProperties(rol.get(0), rolDto);

		Set<RolDto> setRoles = new HashSet<RolDto>();
		setRoles.add(rolDto);

		UserDto userDto = new UserDto();
		userDto.setActivo(Boolean.TRUE);
		userDto.setEditable(Boolean.TRUE);
		userDto.setNombreUsuario("Guili Lujano Sanchez");
		userDto.setUsuario("glujano");
		userDto.setPassword("glujanos");
		userDto.setRoles(setRoles);

		UserDto userDtoSave = impl.agregarUsuario(userDto);
		assertNotNull(userDtoSave.getId());
	}

	@Test
	public void getAllUser() {
		List<UserDto> listaUserDto = impl.getUserAll();
		assertNotNull(listaUserDto);
	}

	@Test
	public void getDtoRolUser() {
		UserRolDto listaUserDto = impl.obtenerRolesUsuario("sistema");

		assertNotNull(listaUserDto);
	}

	@Test
	public void getMenu() {
		List<ModuloAgrupacionDetalleDto> menu = impl.getMenu("sistema");

		assertNotNull(menu);
	}

	@Test
	public void getUsuarios() {
		List<UserDto> usuario = impl.search("rbasurto   ");

		System.out.println(usuario);
	}

	@Test
	public void Recursivo() throws Exception {

		List<CatalogoAreaAdministrativa> catalogoAreaAdministrativas = new ArrayList<>();

		CatalogoAreaAdministrativa catalogoAreaAdministrativa = new CatalogoAreaAdministrativa();
		catalogoAreaAdministrativa.setId((long) 1);
		catalogoAreaAdministrativa.setDescripcion("padre1");
		// catalogoAreaAdministrativa.setIdPadre(0);
		catalogoAreaAdministrativa.setPuesto("puesto1");
		catalogoAreaAdministrativas.add(catalogoAreaAdministrativa);

		CatalogoAreaAdministrativa catalogoAreaAdministrativa1 = new CatalogoAreaAdministrativa();
		catalogoAreaAdministrativa1.setId((long) 2);
		catalogoAreaAdministrativa1.setDescripcion("padre2");
		// catalogoAreaAdministrativa1.setIdPadre(0);
		catalogoAreaAdministrativa1.setPuesto("puesto1");
		catalogoAreaAdministrativas.add(catalogoAreaAdministrativa1);

		CatalogoAreaAdministrativa catalogoAreaAdministrativa2 = new CatalogoAreaAdministrativa();
		catalogoAreaAdministrativa2.setId((long) 3);
		catalogoAreaAdministrativa2.setDescripcion("hijo1-padre1");
		// catalogoAreaAdministrativa2.setIdPadre(1);
		catalogoAreaAdministrativa2.setPuesto("puesto1");
		catalogoAreaAdministrativas.add(catalogoAreaAdministrativa2);

		CatalogoAreaAdministrativa catalogoAreaAdministrativa3 = new CatalogoAreaAdministrativa();
		catalogoAreaAdministrativa3.setId((long) 4);
		catalogoAreaAdministrativa3.setDescripcion("hijo2-padre1");
		catalogoAreaAdministrativa3.setPuesto("puesto1");
		// catalogoAreaAdministrativa3.setIdPadre(1);
		catalogoAreaAdministrativas.add(catalogoAreaAdministrativa3);

		CatalogoAreaAdministrativa catalogoAreaAdministrativa4 = new CatalogoAreaAdministrativa();
		catalogoAreaAdministrativa4.setId((long) 5);
		catalogoAreaAdministrativa4.setDescripcion("hijo1-hijo1-padre1");
		// catalogoAreaAdministrativa4.setIdPadre(3);
		catalogoAreaAdministrativa4.setPuesto("puesto1");
		catalogoAreaAdministrativas.add(catalogoAreaAdministrativa4);

		this.impl.getrecursivo(catalogoAreaAdministrativas);

	}
}
