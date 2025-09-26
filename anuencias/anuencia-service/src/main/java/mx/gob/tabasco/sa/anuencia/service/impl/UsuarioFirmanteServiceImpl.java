package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.UsuarioFirmanteDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoTipoFirma;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.model.UsuarioFirmante;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoTipoFirmaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.UserRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.UsuarioFirmanteRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.UsuarioFirmanteMapperImpl;
import mx.gob.tabasco.sa.anuencia.mapper.impl.UsuarioMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.UsuarioFirmanteService;

@Service("usuarioFirmanteServiceImpl")
public class UsuarioFirmanteServiceImpl implements UsuarioFirmanteService{
	
	private UsuarioFirmanteMapperImpl usuarioFirmanteMapperImpl = new UsuarioFirmanteMapperImpl();
	
	private UsuarioMapperImpl usuarioMapperImpl = new UsuarioMapperImpl();
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private CatalogoTipoFirmaRepository catalogoTipoFirmaRepository;
	
	@Autowired
	private	UsuarioFirmanteRepository usuarioFirmanteRepository;

	@Override
	@Transactional(readOnly = true)
	public List<UsuarioFirmanteDto> list() {
		UsuarioFirmante usuarioFirmante = new UsuarioFirmante();
		usuarioFirmante.setActivo(true);
		return null;
	}
	
	
	@Override
	@Transactional
	public UsuarioFirmanteDto getUsuarioFirmante(String username, String numeroCertificado, String tipoFirmante) {
		
		User usuarioResponse = userRepository.findByUsuario(username);				
		if (usuarioResponse == null) {
			throw new RuntimeException("El usuario " + username + " no se encontro.");
		}
		
		CatalogoTipoFirma tipoFirma = catalogoTipoFirmaRepository.findByCodigo(tipoFirmante);
		
		if (tipoFirma == null) {
			throw new RuntimeException("El tipo de firma no se encontro.");
		}								
		
		UsuarioFirmante usuarioFirmantResponse = usuarioFirmanteRepository.findByUsuarioAndNumCertificadoAndCatalogoTipoFirma(usuarioResponse, numeroCertificado, tipoFirma);
		if (usuarioFirmantResponse == null) {
			throw new RuntimeException("El usuario " + username + " no es válido para la firma correspondiente.");
		}
		
		return usuarioFirmanteMapperImpl.mapUsuarioFirmante(usuarioFirmantResponse);
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<UsuarioFirmanteDto> obtenerUsuariosFirmantes() {
		List<UsuarioFirmanteDto> listaRespuesta = new ArrayList<UsuarioFirmanteDto>();
		List<UsuarioFirmante> listaConsulta = usuarioFirmanteRepository.findAll();
		listaConsulta = listaConsulta.stream().map(firmante -> {
			firmante.getUsuario();
			firmante.getCatalogoTipoFirma();
			return firmante;
		}).collect(Collectors.toList());
						
		if (!listaConsulta.isEmpty()) {
			listaRespuesta.addAll(usuarioFirmanteMapperImpl.mapUsuariosFirmantes(listaConsulta));
		}
		
		return listaRespuesta;
	}
	
	@Override
	@Transactional(readOnly = true)
	public UsuarioFirmanteDto obtenerUsuarioFirmante(Long id) {
		Optional<UsuarioFirmante> usuarioRespuesta = usuarioFirmanteRepository.findById(id);
		
		if (!usuarioRespuesta.isPresent()) {
			throw new RuntimeException("El usuario firmante no se encontro.");
		}
		
		return usuarioFirmanteMapperImpl.mapUsuarioFirmante(usuarioRespuesta.get());
	}
	
	@Override
	@Transactional
	public UsuarioFirmanteDto guardarUsuarioFirmante(UsuarioFirmanteDto usuarioFirmanteDto) {
		User usuario = userRepository.findByUsuario(usuarioFirmanteDto.getUsuario());				
		
		if (usuario == null) {
			throw new RuntimeException("El usuario " + usuarioFirmanteDto.getUsuario() + " no se encontro.");
		}
		
		Optional<CatalogoTipoFirma> tipoFirma = catalogoTipoFirmaRepository.findById(usuarioFirmanteDto.getCatalogoTipoFirma());
		
		if (!tipoFirma.isPresent()) {
			throw new RuntimeException("El tipo de firma no se encontro.");
		}
		
		List<UsuarioFirmante> firmantes = usuarioFirmanteRepository.findByUsuarioAndCatalogoTipoFirmaAndActivo(usuario, tipoFirma.get(), Boolean.TRUE);
		
		if (!firmantes.isEmpty()) {
			throw new RuntimeException("La cuenta de usuario " + usuario.getUsuario() + " ya tiene un registro activo de firmante con el mismo tipo de firma.");
		}
		
		UsuarioFirmante usuarioFirmante = new UsuarioFirmante();
		usuarioFirmante.setUsuario(usuario);
		usuarioFirmante.setCatalogoTipoFirma(tipoFirma.get());
		usuarioFirmante.setNombre(usuarioFirmanteDto.getNombre());
		usuarioFirmante.setNumCertificado(usuarioFirmanteDto.getNumCertificado());
		usuarioFirmante.setActivo(true);
		usuarioFirmante.setTituloUsuario(usuarioFirmanteDto.getTituloUsuario());
		usuarioFirmante.setCerOriginal(usuarioFirmanteDto.getCerOriginal());
		usuarioFirmante.setKeyOriginal(usuarioFirmanteDto.getKeyOriginal());
//		usuarioFirmante.setContraseniaSat(usuarioFirmanteDto.getContraseniaSat());
		usuarioFirmante.setCargoUsuarioFirmante(usuarioFirmanteDto.getCargoUsuarioFirmante());
		usuarioFirmante.setVigenciaCertificado(usuarioFirmanteDto.getVigenciaCertificado());
		usuarioFirmante.setFechaValidacion(usuarioFirmanteDto.getFechaValidacion());
		usuarioFirmante = usuarioFirmanteRepository.save(usuarioFirmante);
		
		usuarioFirmanteDto.setId(usuarioFirmante.getId());
		usuarioFirmanteDto.setActivo(true);
		
		return usuarioFirmanteDto;
	}
	
	@Override
	@Transactional
	public UsuarioFirmanteDto actualizarUsuarioFirmante(UsuarioFirmanteDto usuarioFirmanteDto) {
		User usuario = userRepository.findByUsuario(usuarioFirmanteDto.getUsuario());				
		
		if (usuario == null) {
			throw new RuntimeException("El usuario " + usuarioFirmanteDto.getUsuario() + " no se encontro.");
		}
		
		Optional<CatalogoTipoFirma> tipoFirma = catalogoTipoFirmaRepository.findById(usuarioFirmanteDto.getCatalogoTipoFirma());
		
		if (!tipoFirma.isPresent()) {
			throw new RuntimeException("El tipo de firma no se encontro.");
		}
		
		List<UsuarioFirmante> consultaFirmantes = usuarioFirmanteRepository.findByUsuarioAndCatalogoTipoFirmaAndActivoAndIdNot(usuario, tipoFirma.get(), Boolean.TRUE, usuarioFirmanteDto.getId());
		
		if (!consultaFirmantes.isEmpty()) {
			throw new RuntimeException("La cuenta de usuario " + usuario.getUsuario() + " ya tiene un registro activo con el tipo " + tipoFirma.get().getFormatoSalida() + ".");
		}
		
		UsuarioFirmante usuarioFirmante = new UsuarioFirmante();
		usuarioFirmante.setId(usuarioFirmanteDto.getId());
		usuarioFirmante.setUsuario(usuario);
		usuarioFirmante.setCatalogoTipoFirma(tipoFirma.get());
		usuarioFirmante.setNombre(usuarioFirmanteDto.getNombre());
		usuarioFirmante.setNumCertificado(usuarioFirmanteDto.getNumCertificado());
		usuarioFirmante.setActivo(true);
		usuarioFirmante.setTituloUsuario(usuarioFirmanteDto.getTituloUsuario());
		usuarioFirmante.setCerOriginal(usuarioFirmanteDto.getCerOriginal());
		usuarioFirmante.setKeyOriginal(usuarioFirmanteDto.getKeyOriginal());
//		usuarioFirmante.setContraseniaSat(usuarioFirmanteDto.getContraseniaSat());
		usuarioFirmante.setCargoUsuarioFirmante(usuarioFirmanteDto.getCargoUsuarioFirmante());
		usuarioFirmante.setVigenciaCertificado(usuarioFirmanteDto.getVigenciaCertificado());
		usuarioFirmante.setFechaValidacion(usuarioFirmanteDto.getFechaValidacion());
		
		usuarioFirmante = usuarioFirmanteRepository.save(usuarioFirmante);
		usuarioFirmanteDto.setActivo(true);
		
		return usuarioFirmanteDto;
	}
	
	public UsuarioFirmanteDto activarDesactivarFirmante(UsuarioFirmanteDto usuarioFirmanteDto, long id, Boolean estatus_nuevo) {
		Optional<UsuarioFirmante> firmante = usuarioFirmanteRepository.findById(id);
		
		if (!firmante.isPresent()) {
			throw new RuntimeException("El usuario firmante no fue encontrado.");
		}
		
		if (estatus_nuevo) {
			User usuario = userRepository.findByUsuario(firmante.get().getUsuario().getUsuario());				
			
			if (usuario == null) {
				throw new RuntimeException("El usuario " + firmante.get().getUsuario().getUsuario() + " no se encontro.");
			}
			
			Optional<CatalogoTipoFirma> tipoFirma = catalogoTipoFirmaRepository.findById(firmante.get().getCatalogoTipoFirma().getId());
			
			if (!tipoFirma.isPresent()) {
				throw new RuntimeException("El tipo de firma no se encontro.");
			}
			
			List<UsuarioFirmante> consultaFirmantes = usuarioFirmanteRepository.findByUsuarioAndCatalogoTipoFirmaAndActivo(usuario, tipoFirma.get(), Boolean.TRUE);
			
			if (!consultaFirmantes.isEmpty()) {
				throw new RuntimeException("La cuenta de usuario " + usuario.getUsuario() + " ya tiene un registro activo con el tipo " + tipoFirma.get().getFormatoSalida() + ".");
			}
			
			firmante.get().setActivo(Boolean.TRUE);
		} else {
			firmante.get().setActivo(Boolean.FALSE);
		}
		
		usuarioFirmanteRepository.save(firmante.get());
		
		return usuarioFirmanteMapperImpl.mapUsuarioFirmante(firmante.get());
				
	}
}
