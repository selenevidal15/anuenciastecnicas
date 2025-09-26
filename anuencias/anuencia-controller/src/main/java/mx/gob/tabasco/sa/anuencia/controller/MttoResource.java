package mx.gob.tabasco.sa.anuencia.controller;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/mtto")
public class MttoResource {
	@Autowired
	private HttpServletRequest request;

	@GetMapping("/getRemoteHost")
	public Map<String, String> getRemoteHost() {
		Map<String, String> response = new HashMap<>();;
		response.put("ip", request.getRemoteHost());
		return response;
	}

}
