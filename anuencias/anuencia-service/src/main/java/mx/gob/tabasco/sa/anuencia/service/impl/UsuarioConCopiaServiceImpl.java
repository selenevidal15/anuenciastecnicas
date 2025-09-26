package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mx.gob.tabasco.sa.anuencia.data.dto.UsuarioConCopiaDto;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaLote;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.model.UsuarioConCopia;
import mx.gob.tabasco.sa.anuencia.data.repository.UserRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.UsuarioConCopiaRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.UsuarioConCopiaMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.UsuarioConCopiaService;

@Service("usuarioConCopiaServiceImpl")
public class UsuarioConCopiaServiceImpl implements UsuarioConCopiaService {
	
	@Autowired
	UsuarioConCopiaRepository usuarioConCopiaRepository;
	
	@Autowired
	UserRepository userRepository;

	UsuarioConCopiaMapperImpl usuarioConCopiaMapperImpl = new UsuarioConCopiaMapperImpl();

	@Override
	public UsuarioConCopiaDto guardar(UsuarioConCopiaDto usuarioConCopiaDto) {
		// TODO Auto-generated method stub
		UsuarioConCopia usuarioConCopia = new UsuarioConCopia();
		
		User usuario = userRepository.findByUsuario(usuarioConCopiaDto.getUsuario());
		
		usuarioConCopia = usuarioConCopiaMapperImpl.populate(usuarioConCopiaDto, usuario);
		
		usuarioConCopiaRepository.save(usuarioConCopia);
		
		return usuarioConCopiaMapperImpl.map(usuarioConCopia);
	}

	@Override
	public UsuarioConCopiaDto actualizar(UsuarioConCopiaDto usuarioConCopiaDto) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<UsuarioConCopiaDto> listaByUsuario(String usuario) {
		// TODO Auto-generated method stub
		List<UsuarioConCopiaDto> listaResponse = new ArrayList<>();
		User usuarioConsulta = userRepository.findByUsuario(usuario);
		
		List<UsuarioConCopia> listaConsulta = usuarioConCopiaRepository.findByUsuario(usuarioConsulta);
		
		if(!listaConsulta.isEmpty()) {
			listaResponse.addAll(usuarioConCopiaMapperImpl.mapList(listaConsulta));
		}
		
		return listaResponse;
	}

	@Override
	public void eliminar(long idUsuarioConCopia) {
		// TODO Auto-generated method stub
		Optional<UsuarioConCopia> usuarioCC = usuarioConCopiaRepository.findById(idUsuarioConCopia);

		if (!usuarioCC.isPresent()) {
			throw new RuntimeException("No se encontró el registro de usuario con copia => " + idUsuarioConCopia);
		}

		usuarioConCopiaRepository.delete(usuarioCC.get());
	}

}
