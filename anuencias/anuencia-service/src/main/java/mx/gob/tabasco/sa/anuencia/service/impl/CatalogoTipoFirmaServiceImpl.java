package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoTipoFirmaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoTipoFirma;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoTipoFirmaRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.CatalogoTipoFirmaMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.CatalogoTipoFirmaService;

@Service("catalogoTipoFirmaServiceImpl")
public class CatalogoTipoFirmaServiceImpl implements CatalogoTipoFirmaService {
	
	private CatalogoTipoFirmaMapperImpl catalogoTipoFirmaMapperImpl = new CatalogoTipoFirmaMapperImpl();
	
	@Autowired
	private CatalogoTipoFirmaRepository catalogoTipoFirmaRepository;
	
	@Override
	@Transactional(readOnly = true)
	public List<CatalogoTipoFirmaDto> obtenerCatalogoTiposFirmas() {
		List<CatalogoTipoFirmaDto> listaRespuesta = new ArrayList<CatalogoTipoFirmaDto>();
		List<CatalogoTipoFirma> listaConsulta = catalogoTipoFirmaRepository.findAll();
		
		if (!listaConsulta.isEmpty()) {
			listaRespuesta.addAll(catalogoTipoFirmaMapperImpl.mapCatalogoTiposFirmas(listaConsulta));
		}
		
		return listaRespuesta;
	}
	
	@Override
	@Transactional(readOnly = true)
	public CatalogoTipoFirmaDto obtenerCatalogoTipoFirma(Long id) {
		Optional<CatalogoTipoFirma> catalogoTipoFirma = catalogoTipoFirmaRepository.findById(id);
		
		if (!catalogoTipoFirma.isPresent()) {
			throw new RuntimeException("No se encontro el catálogo de tipo firma.");
		}
		
		return catalogoTipoFirmaMapperImpl.mapCatalogoTipoFirma(catalogoTipoFirma.get());
	}
	
}
