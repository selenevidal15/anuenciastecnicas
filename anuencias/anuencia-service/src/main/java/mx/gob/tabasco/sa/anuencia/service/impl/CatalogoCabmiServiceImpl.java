package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.bean.MigraCabmi;
import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoCabmiDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoCabmis;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoCabmiRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoPartidaRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.CatalogoCabmiMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.CatalogoCabmiService;

@Service("catalogoCabmiServiceImpl")
@Transactional(readOnly = true)
public class CatalogoCabmiServiceImpl implements CatalogoCabmiService {
	
	@Autowired
	CatalogoPartidaRepository partidaRepository;
	
	@Autowired
	CatalogoCabmiRepository cabmiRepository;
	
	@Autowired
	CatalogoCabmiMapperImpl catalogoCabmiMapperImpl = new CatalogoCabmiMapperImpl();
	
	@Override
	public List<CatalogoCabmiDto> list() {
		List<CatalogoCabmiDto> listaResponse = new ArrayList<>();
		//List<CatalogoCabmis> listaConsulta = cabmiRepository.findAll();
		List<CatalogoCabmis> listaConsulta = cabmiRepository.findByPartidaIsNotNull();
		
		if(!listaConsulta.isEmpty()) {
			listaResponse.addAll(catalogoCabmiMapperImpl.mapCatalogosCabmi(listaConsulta));
		}
		
		return listaResponse;
	}
	
	@Override
	@Transactional(readOnly = false)
	public CatalogoCabmiDto guardar(CatalogoCabmiDto cabmi) {
		Optional<CatalogoCabmis> catalogoCabmi = cabmiRepository.findByCodigoCabmi(cabmi.getCodigoCabmi());
		if (catalogoCabmi == null) {
			cabmi.setActivo(Boolean.TRUE);
			CatalogoCabmis catalogoNew = cabmiRepository.save(this.convertEntity(cabmi));
			return this.catalogoCabmiMapperImpl.mapCatalogoCabmi(catalogoNew);
		}
		else {
			throw new RuntimeException("El Catalogo Cabmi con codigo: " + cabmi.getCodigoCabmi() + " ya existe");
		}
	}
	
	@Transactional
	public CatalogoCabmis convertEntity(CatalogoCabmiDto cabmi) {
		Optional<CatalogoPartidas> partida = partidaRepository.findById(cabmi.getPartida().getId());
		if (!partida.isPresent()){
			throw new RuntimeException("No se encontró la partida: " + cabmi.getPartida().getId());
		}
		
		return catalogoCabmiMapperImpl.populateCatalogoCabmi(cabmi, partida.get());
	}
	
	@Override
	@Transactional
	public CatalogoCabmiDto cambiarEstado(Long id, Boolean estado) {

		Optional<CatalogoCabmis> cabmi = cabmiRepository.findById(id);

		if (estado) {
			cabmi.get().setActivo(Boolean.TRUE);
		} else {
			cabmi.get().setActivo(Boolean.FALSE);
		}

		cabmiRepository.save(cabmi.get());

		return catalogoCabmiMapperImpl.mapCatalogoCabmi(cabmi.get());
	}
	
	
	@Override
	@Transactional 
	public Map<String, Object> mergeCabmi(List<LinkedHashMap<String, String>> lstCabmi) {
				
		List<MigraCabmi> lstMigra = new ArrayList<MigraCabmi>();
		lstCabmi.forEach(y -> {
			MigraCabmi migra = new MigraCabmi();			
			migra.setCODIGO_CABMI(y.get("CODIGO_CABMI"));
			migra.setCVE_ESTATUS_CABMI(y.get("CVE_ESTATUS_CABMI"));
			migra.setNOMBRE_CABMI(y.get("NOMBRE_CABMI"));
			migra.setNOMBRE_PARTIDA_PPTAL(y.get("NOMBRE_PARTIDA_PPTAL"));
			migra.setCABMI_ACTIVO(Integer.parseInt(y.get("CABMI_ACTIVO")));
			migra.setNUM_PARTIDA_PPTAL(y.get("NUM_PARTIDA_PPTAL"));
			lstMigra.add(migra);
		});
				
		Map<String, Object> response = new HashMap<>();
				
		Iterator<MigraCabmi> it= lstMigra.iterator();		
		MigraCabmi migra = new MigraCabmi();
				
		while(it.hasNext()) {
		  migra = it.next();		  
		  		  
		  Optional<CatalogoPartidas> partidaConsulta = partidaRepository.findByCodigo(migra.getNUM_PARTIDA_PPTAL());
		  //buscar si existe partida
		  if (partidaConsulta.isPresent()) {
			  CatalogoCabmis cabmi = new CatalogoCabmis();
			  Optional<CatalogoCabmis> cabmiConsulta = cabmiRepository.findByCodigoCabmi(migra.getCODIGO_CABMI());			  
			  if(cabmiConsulta.isPresent()) {	
				  //actualiza
				  cabmi = cabmiConsulta.get();
				  cabmi.setNombreCabmi(migra.getNOMBRE_CABMI());				  
				  if (migra.getCABMI_ACTIVO()==1)
					  cabmi.setActivo(true);
				  else
					  cabmi.setActivo(false);
				  CatalogoCabmis cabmiSave = cabmiRepository.save(cabmi);
			  }else {
				  //inserta
				  cabmi.setCodigoCabmi(migra.getCODIGO_CABMI());
				  cabmi.setNombreCabmi(migra.getNOMBRE_CABMI());
				  cabmi.setPartida(partidaConsulta.get());				  
				  if (migra.getCABMI_ACTIVO()==1)
					  cabmi.setActivo(true);
				  else
					  cabmi.setActivo(false);
				  CatalogoCabmis cabmiSave = cabmiRepository.save(cabmi);
			  }
		  }
		  		  
		}		 
		
		 response.put("mensaje", "El Archivo se cargo correctamente");
		 response.put("resultado", "SUCCESS");		 
		 //response.put("resultado", "WARNING");
		 //response.put("articulosError",archivoMigracionError);
		return response;
			 
	}
		
	
	@Override
	public List<CatalogoCabmiDto> listByPartida(Long idPartida){
		
		List<CatalogoCabmiDto> listaResponse = new ArrayList<>();
		Optional<CatalogoPartidas> partidaConsulta = partidaRepository.findById(idPartida);
		
		if(!partidaConsulta.isPresent()) {
			throw new RuntimeException("No se encontró la partida -> " + idPartida);
		}
		
		List<CatalogoCabmis> listaConsulta = cabmiRepository.findByPartidaAndActivo(partidaConsulta.get(), true);
		
		if(!listaConsulta.isEmpty() ) {
			listaResponse.addAll(catalogoCabmiMapperImpl.mapCatalogosCabmi(listaConsulta));
		}
		
		return listaResponse;
		
	}

}
