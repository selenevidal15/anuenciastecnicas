package mx.gob.tabasco.sa.anuencia.service.impl;

import mx.gob.tabasco.sa.anuencia.data.model.DominioValido;
import mx.gob.tabasco.sa.anuencia.data.repository.DominioValidoRepository;
import mx.gob.tabasco.sa.anuencia.service.DominioValidoService;
import mx.gob.tabasco.sa.anuencia.data.dto.DominioValidoDto;

import java.util.ArrayList;
import java.util.List;
import org.springframework.data.domain.Example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import mx.gob.tabasco.sa.anuencia.mapper.impl.DominioValidoMapperImpl;

@Service("dominioValidoServiceImpl")
@Transactional(readOnly = true)
public class DominioValidoServiceImpl implements DominioValidoService {
	
	@Autowired
	DominioValidoRepository dominioValidoRepository;
	
	@Autowired
	DominioValidoMapperImpl dominioValidoMapperImpl; 

	public List<DominioValidoDto> list(){
		DominioValido dominioValido = new DominioValido();
		dominioValido.setActivo(Boolean.TRUE);
		
		List<DominioValido> dominioValidos = dominioValidoRepository.findAll(Example.of(dominioValido));
		
		return dominioValidoMapperImpl.mapListaDominioValido(dominioValidos); 
	}
	
	
	public List<DominioValidoDto> getByDominio(String correo) {		
		String dominioCorreo = correo.substring(correo.lastIndexOf("@")+1);	
		DominioValido dominioValido = new DominioValido();
		dominioValido.setActivo(Boolean.TRUE);		
		List<DominioValido> lstDominioValido = new ArrayList<DominioValido>();
				
		List<DominioValido> dominioValidos = dominioValidoRepository.findAll(Example.of(dominioValido));
		
		if (!dominioValidos.isEmpty() && dominioValidos.size() > 0) {			
			dominioValidos.forEach(dominio -> {				
				//System.out.println("dominiobd:"+dominio.getDominio()+" dominiocorreo:"+dominioCorreo);
				if (dominio.getDominio().equalsIgnoreCase(dominioCorreo)) {
					lstDominioValido.add(dominio);					
				}
			});
			
		}
		
		return dominioValidoMapperImpl.mapListaDominioValido(lstDominioValido);
	}
}
