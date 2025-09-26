package mx.gob.tabasco.sa.anuencia.service.impl;

import java.lang.management.ManagementFactory;
import java.lang.management.RuntimeMXBean;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.service.MttoService;

@Service
@Repository("mttoServiceImpl")
@Transactional(readOnly = true)
public class MttoServiceImpl implements MttoService {
	static final String NOMBRE_APLICACION = "anuencias";

	private RuntimeMXBean runtimeBean = ManagementFactory.getRuntimeMXBean();
	Map<String, String> systemProperties = runtimeBean.getSystemProperties();
    Set<String> keys = systemProperties.keySet();
	
	@Override
	public Map<String, String> getSystemProperties() {		
        for (String key : keys) {
            String value = systemProperties.get(key);
            System.out.printf("[%s] = %s.\n", key, value);
        }
        
		return systemProperties;  
	}
	
	public String getSystemProperty(String key) {
		return systemProperties.get(key);
		
	}
}
