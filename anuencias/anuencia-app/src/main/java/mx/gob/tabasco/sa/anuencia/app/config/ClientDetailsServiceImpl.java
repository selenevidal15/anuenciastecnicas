package mx.gob.tabasco.sa.anuencia.app.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.provider.ClientDetails;
import org.springframework.security.oauth2.provider.ClientDetailsService;
import org.springframework.security.oauth2.provider.ClientRegistrationException;
import org.springframework.security.oauth2.provider.client.BaseClientDetails;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.repository.UserRepository;

@Service
@Repository("anClientDetailsService")
@Transactional(readOnly=true)
public class ClientDetailsServiceImpl implements ClientDetailsService {
private static Logger logger = LoggerFactory.getLogger(ClientDetailsServiceImpl.class);
	
	private static final int ONE_DAY = 60 * 60 * 24;
	
	@Autowired
	private UserRepository userRepository;

	public ClientDetails loadClientByClientId(String username) throws ClientRegistrationException {
		if(this.userRepository == null) {
			throw new RuntimeException("The Database has a problem. Please contact to the administrator!");
		}
		
		logger.error("Get the User {} from database", username);
		User user = (User)this.userRepository.findByUsuario(username);
		if(user == null) {
			logger.error("The user {} does not exists", username);
			throw new RuntimeException("El usuario " + username + " no existe");
		}
		
		
		/*
		 * 
		 * String clientId, String resourceIds
		 * , String scopes = UsuarioScope, Scope {"read", "write", "trust"}
			, String grantTypes  == UsuarioGrantType, GrantType
			, String authorities  == Rol
			, String redirectUris == URLs Access
			*/
		
		BaseClientDetails clientDetails = new BaseClientDetails(user.getUsuario(), null, "read, write", "password,authorization_code, refresh_token, implicit", "ROLE_CLIENT, ROLE_TRUSTED_CLIENT", "/api/home/userInfo");
		clientDetails.setClientId(user.getUsuario());
		clientDetails.setClientSecret(user.getPassword());
		clientDetails.setAccessTokenValiditySeconds(43200);
		clientDetails.setRefreshTokenValiditySeconds(ONE_DAY);
		return clientDetails;
	}
}
