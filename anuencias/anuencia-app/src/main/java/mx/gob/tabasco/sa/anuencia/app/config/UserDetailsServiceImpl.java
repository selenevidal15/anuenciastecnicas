package mx.gob.tabasco.sa.anuencia.app.config;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.model.Rol;
import mx.gob.tabasco.sa.anuencia.data.repository.UserRepository;

@Service
@Repository("slUserDetailsService")
@Transactional(readOnly=true)
public class UserDetailsServiceImpl implements UserDetailsService {
	private static Logger logger = LoggerFactory.getLogger(UserDetailsServiceImpl.class);
	
	@Autowired
	private UserRepository userRepository;
	
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		logger.error("Get the User {} from database", username);
		return userSearch(username);
	}
	
	private UserDetails userSearch(String username) {
		if(this.userRepository == null) {
			throw new RuntimeException("The Database has a problem. Please contact to the administrator!");
		}
		
		User usuario = (User)this.userRepository.findByUsuario(username);
	
		if(usuario == null) {
			logger.error("The user {} does not exists", username);
			throw new RuntimeException("El usuario " + username + " no existe");
		}
		
		logger.info("The user {} was found", usuario.getUsuario());
		
		List<GrantedAuthority> authorities = searchRol(usuario);
		
		logger.info("The user contains {} roles", authorities.size());
		
		UserDetails details = new org.springframework.security.core.userdetails.User(
			usuario.getUsuario()
			, usuario.getPassword()
			, usuario.getAccountNonExpired(),
			usuario.getAccountNonLocked(), 
			usuario.getCredentialsNonExpired(), true
			, authorities
		);
		return details;
	}

	private List<GrantedAuthority> searchRol(User usuario){
		List<GrantedAuthority> authorities = new ArrayList<GrantedAuthority>();
		
		for(Rol role : usuario.getRol()) {
			authorities.add(new GrantedAuthorityImpl(role.getCodigo()));
		}
		return authorities;
	}
}
