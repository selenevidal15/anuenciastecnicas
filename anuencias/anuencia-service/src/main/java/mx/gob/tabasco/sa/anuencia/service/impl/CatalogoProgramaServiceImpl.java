package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoProgramaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPrograma;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoProgramaRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.CatalogoProgramaMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.CatalogoProgramaService;

@Service("catalogoProgramaServiceImpl")
public class CatalogoProgramaServiceImpl implements CatalogoProgramaService {

	@Autowired
	CatalogoProgramaRepository programaRepository;

	CatalogoProgramaMapperImpl programaMapperImpl = new CatalogoProgramaMapperImpl();

	@Override
	public CatalogoProgramaDto guardar(CatalogoProgramaDto programa) {
		if (programa.getId() != null && programa.getId() > 0) {
			throw new RuntimeException("El programa ya existe.");
		}
		
		CatalogoPrograma prog = new CatalogoPrograma();
		prog.setId(0L);
		prog.setCodigo(programa.getCodigo());
		prog.setDescripcion(programa.getDescripcion());
		prog.setNivel(2);
		prog.setActivo(true);
		prog.setOrden(programa.getOrden());
		prog = programaRepository.save(prog);
		return programaMapperImpl.mapProyecto(prog);
	}
	
	@Override
	public CatalogoProgramaDto actualizar(CatalogoProgramaDto programa) {
		CatalogoPrograma programaBD = programaRepository.findById(programa.getId()).orElse(null);
		
		if(programaBD == null) throw new RuntimeException("El programa no se encontro.");
		
		programaBD.setCodigo(programa.getCodigo());
		programaBD.setDescripcion(programa.getDescripcion());
		programaBD.setNivel(programa.getNivel());
		programaBD.setActivo(programa.isActivo());
		programaBD.setOrden(programa.getOrden());
		programaBD = programaRepository.save(programaBD);
		
		return programaMapperImpl.mapProyecto(programaBD);
	}

	@Override
	public CatalogoProgramaDto eliminar(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public CatalogoProgramaDto getById(Long id) {
		CatalogoPrograma programaBD = programaRepository.findById(id).orElse(null);
		
		if(programaBD == null) throw new RuntimeException("El programa no se encontro.");
		
		return programaMapperImpl.mapProyecto(programaBD);
	}

	@Override
	public List<CatalogoProgramaDto> listaProgramas() {
		return programaMapperImpl.mapProgramas(programaRepository.findAll());
	}
	
	@Override
	public CatalogoProgramaDto activarDesactivarEstatus(Long id, boolean estado) {
		CatalogoPrograma programaBD = programaRepository.findById(id).orElse(null);
		
		if (programaBD == null) throw new RuntimeException("El programa no se encontro.");
		
		programaBD.setActivo(estado);
		programaBD = programaRepository.save(programaBD);
		
		return programaMapperImpl.mapProyecto(programaBD);
	}

}
