package mx.gob.tabasco.sa.anuencia.data.test.repository;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;

import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.repository.UserRepository;
import mx.gob.tabasco.sa.anuencia.data.test.config.JpaConfigurationTest1;


@RunWith(SpringRunner.class)
@ContextConfiguration(classes= {JpaConfigurationTest1.class})
public class UserRepositoryTest1 {
	@Autowired
	private UserRepository userRepository;
	
	@Test
	public void testUser() {
		User user = userRepository.findByUsuario("sistema");
		assertNotNull(user);
		assertEquals("sistema", user.getUsuario());
	}
}
