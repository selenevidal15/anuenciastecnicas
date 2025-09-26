package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoAreaAdministrativaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoEntidadesDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoImagenesDto;
import mx.gob.tabasco.sa.anuencia.data.dto.EntidadFederativaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.MunicipioDto;
import mx.gob.tabasco.sa.anuencia.data.dto.RolDto;
import mx.gob.tabasco.sa.anuencia.data.dto.UserDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoAreaAdministrativa;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoEntidades;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.data.model.Municipio;
import mx.gob.tabasco.sa.anuencia.data.model.Rol;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.mapper.UsuarioMapper;

@Component
public class UsuarioMapperImpl implements UsuarioMapper {
	@Autowired
	RolMapperImpl rolImpl = new RolMapperImpl();

	public UserDto mapUsuario(User usuario) {
		UserDto userDto = new UserDto();
		List<RolDto> rolListDto = new ArrayList<RolDto>();
		
		BeanUtils.copyProperties(usuario, userDto);

		if (!CollectionUtils.isEmpty(usuario.getRol())) {
		

			rolListDto.addAll(usuario.getRol().stream().map(rol -> {
				RolDto rolDto = rolImpl.mapRol(rol);

				return rolDto;
			}).collect(Collectors.toList()));
			
			userDto.setRoles(rolListDto);
		}

		if(usuario.getAreaAdministrativa() != null ) {
			CatalogoAreaAdministrativaDto catalogoAreaAdministrativaDto = new CatalogoAreaAdministrativaDto();
			catalogoAreaAdministrativaDto.setId(usuario.getAreaAdministrativa().getId());
			catalogoAreaAdministrativaDto.setCodigo(usuario.getAreaAdministrativa().getCodigo());
			catalogoAreaAdministrativaDto.setFormatoSalida(usuario.getAreaAdministrativa().getFormatoSalida());
			catalogoAreaAdministrativaDto.setIdEntidad(usuario.getAreaAdministrativa().getCatalogoEntidades().getId());
			catalogoAreaAdministrativaDto.setCodigoEntidad(usuario.getAreaAdministrativa().getCatalogoEntidades().getCodigo());
			catalogoAreaAdministrativaDto.setFormatoSalidaEntidad(usuario.getAreaAdministrativa().getCatalogoEntidades().getFormatoSalida());
			catalogoAreaAdministrativaDto.setPuesto(usuario.getAreaAdministrativa().getPuesto());
			userDto.setCatalogoAreaAdministrativaDto(catalogoAreaAdministrativaDto);
		}
		
		if(usuario.getCatalogoEntidades() != null) {
			CatalogoEntidadesDto catalogoEntidadesDto = new CatalogoEntidadesDto();
			catalogoEntidadesDto.setId(usuario.getCatalogoEntidades().getId());
			catalogoEntidadesDto.setCodigo(usuario.getCatalogoEntidades().getCodigo());
			catalogoEntidadesDto.setDescripcion(usuario.getCatalogoEntidades().getDescripcion());
			catalogoEntidadesDto.setFormatoSalida(usuario.getCatalogoEntidades().getFormatoSalida());
			catalogoEntidadesDto.setActivo(usuario.getCatalogoEntidades().getActivo());		
			catalogoEntidadesDto.setRfc(usuario.getCatalogoEntidades().getRfc());
			catalogoEntidadesDto.setIdTipoEntidad(usuario.getCatalogoEntidades().getTipoEntidad().getId());
			catalogoEntidadesDto.setDescripcionTipoEntidad(usuario.getCatalogoEntidades().getTipoEntidad().getDescripcionTipoEntidad());
			
			userDto.setCatalogoEntidadesDto(catalogoEntidadesDto);
		
		}
		
		if(usuario.getMunicipio() != null ) {
			EntidadFederativaDto entidadFederativaDto = new EntidadFederativaDto();
			entidadFederativaDto.setId(usuario.getMunicipio().getEntidadFederativa().getId());
			entidadFederativaDto.setCodigo(usuario.getMunicipio().getEntidadFederativa().getCodigo());
			entidadFederativaDto.setDescripcion(usuario.getMunicipio().getEntidadFederativa().getDescripcion());
			entidadFederativaDto.setActivo(usuario.getMunicipio().getEntidadFederativa().getActivo());
			
			MunicipioDto municipioDto = new MunicipioDto();
			municipioDto.setId(usuario.getMunicipio().getId());
			municipioDto.setCodigo(usuario.getMunicipio().getCodigo());
			municipioDto.setActivo(usuario.getMunicipio().getActivo());
			municipioDto.setDescripcion(usuario.getMunicipio().getDescripcion());
			municipioDto.setEntidadFederativaDto(entidadFederativaDto);
		
			userDto.setMunicipioDto(municipioDto);
		}
		
		
		if(usuario.getCatalogoImagenes() != null) {
			CatalogoImagenesDto catalogoImagenesDto  = new CatalogoImagenesDto();
			catalogoImagenesDto.setId(usuario.getCatalogoImagenes().getId());
			catalogoImagenesDto.setNombre(usuario.getCatalogoImagenes().getNombre());
			catalogoImagenesDto.setDescripcion(usuario.getCatalogoImagenes().getDescripcion());
			catalogoImagenesDto.setRuta(usuario.getCatalogoImagenes().getRuta());
			
			userDto.setImagen(catalogoImagenesDto);
			
		}
		
		
		return userDto;
	}

	public User populateUsuario(UserDto userDto, CatalogoAreaAdministrativa areaAdministrativa,Collection<Rol> roles, Municipio municipio, CatalogoEntidades catalogoEntidades, CatalogoImagenes catalogoImagenes) {
		User user = new User();
		Set<Rol> setRoles = new HashSet<>();

		BeanUtils.copyProperties(userDto, user);

		if (!CollectionUtils.isEmpty(roles)) {
			roles.forEach(rol -> {
				setRoles.add(rol);
			});
		}

		if (!CollectionUtils.isEmpty(setRoles)) {
			user.setRol(setRoles);
		}

		user.setActivo(userDto.getActivo() != null ? userDto.getActivo() : Boolean.TRUE);
		user.setFechaRegistro(userDto.getFechaRegistro() != null ? userDto.getFechaRegistro() : new Date());
		user.setEditable(userDto.getEditable() != null ? userDto.getEditable() : true);
		user.setAreaAdministrativa(areaAdministrativa != null ? areaAdministrativa:null);
		user.setMunicipio(municipio);
		user.setCatalogoEntidades(catalogoEntidades);
		user.setCatalogoImagenes(catalogoImagenes);
		
		return user;
	}

	@Override
	public List<UserDto> getListaUsuarios(Collection<User> usuarios) {
		List<UserDto> listaUsuarios = new ArrayList<UserDto>();

		listaUsuarios.addAll(usuarios.stream().map(usuario -> {
			UserDto userDto = this.mapUsuario(usuario);
			return userDto;
		}).collect(Collectors.toList()));

		return listaUsuarios;
	}
	
	@Override
	public UserDto getUsuarioByUsuario(User usuario) {

		return this.mapUsuario(usuario);
	}
}
