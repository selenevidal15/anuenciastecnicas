package mx.gob.tabasco.sa.anuencia.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.model.User;

@RestController
@RequestMapping("/api/home")
public class HomeApi {
	@RequestMapping(method=RequestMethod.GET, value="/index")
	public String index() {
		return "Hello";
	}
	
	@RequestMapping(method=RequestMethod.GET, value="/login")
	public User login() {
		User user = new User();
		user.setUsuario("Usuario autenticado");
		return user;
	}
}
