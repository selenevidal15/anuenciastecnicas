package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;
import mx.gob.tabasco.sa.anuencia.data.dto.DominioValidoDto;

public interface DominioValidoService {
	
	List<DominioValidoDto> list();
	
	List<DominioValidoDto> getByDominio(String correo);
}
