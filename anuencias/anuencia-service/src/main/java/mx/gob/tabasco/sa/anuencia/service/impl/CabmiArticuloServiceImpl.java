package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.CabmiArticuloDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoCabmiDto;
import mx.gob.tabasco.sa.anuencia.data.model.CabmiArticulo;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoArticulos;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoCabmis;
import mx.gob.tabasco.sa.anuencia.data.repository.CabmiArticuloRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoArticuloRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoCabmiRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.CabmiArticuloMapperImpl;
import mx.gob.tabasco.sa.anuencia.mapper.impl.CabmiMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.CabmiArticuloService;

@Service("cabmiArticuloServiceImpl")
@Transactional(readOnly = true)
public class CabmiArticuloServiceImpl implements CabmiArticuloService {
	
	@Autowired
	CatalogoArticuloRepository articuloRepository;
	
	@Autowired
	CabmiArticuloRepository cabmiArticuloRepository;
	
	@Autowired
	CatalogoCabmiRepository cabmiRepository;
	
	CabmiArticuloMapperImpl  impl = new CabmiArticuloMapperImpl();
	
	CabmiMapperImpl cabmiImpl = new  CabmiMapperImpl();
	
	@Override
	public List<CabmiArticuloDto> listaByCabmi(Long idCabmi) {
		Optional<CatalogoCabmis> cabmi = this.cabmiRepository.findById(idCabmi);

		List<CabmiArticulo> cabmiArticuloLista = this.cabmiArticuloRepository.findByCabmiAndActivo(cabmi.get(), true);

		if (!cabmi.isPresent()) {
			throw new RuntimeException("No se encontró el id del cabmi  => " + idCabmi);
		}

		return this.impl.mapCabmiArticulos(cabmiArticuloLista);
	}
	
	@Override
	@Transactional
	public CabmiArticuloDto guardar(CabmiArticuloDto cabmiArticulo) {
		cabmiArticulo.setActivo(Boolean.TRUE);
		CabmiArticulo saveObj = this.cabmiArticuloRepository.save(this.convertEntity(cabmiArticulo));
		return this.impl.mapCabmiArticulo(saveObj);
	}
	
	@Override
	@Transactional
	public CabmiArticuloDto actualizar(CabmiArticuloDto cabmiArticulo, Long id) {
		Optional<CabmiArticulo> validaExistencia = this.cabmiArticuloRepository.findById(id);

		if (!validaExistencia.isPresent()) {
			throw new RuntimeException("No se encontró el Cabmi-Articulo  => " + id);
		}

		CabmiArticulo saveObj = this.cabmiArticuloRepository.save(this.convertEntity(cabmiArticulo));

		return this.impl.mapCabmiArticulo(saveObj);
	}
	
	@Transactional
	public CabmiArticulo convertEntity(CabmiArticuloDto cabmiArticuloDto){
		Optional<CatalogoCabmis> cabmi = null;
		Optional<CatalogoArticulos> articulo = null;
		
		if (cabmiArticuloDto.getCabmi().getId() != null) {
			cabmi = cabmiRepository.findById(cabmiArticuloDto.getCabmi().getId());
		}
		
		if (cabmiArticuloDto.getArticulo().getId() != null) {
			articulo = articuloRepository.findById(cabmiArticuloDto.getArticulo().getId());
		}
		
	 return impl.populateCabmiArticulo(cabmiArticuloDto, cabmi != null ? cabmi.get() : null, 
			  articulo != null ? articulo.get(): null);		
	}
	
	
	@Override
	public List<CatalogoCabmiDto> listaByArticulo(Long idArticulo){
		
		List<CatalogoCabmiDto> listaResponse = new ArrayList<>();
		
		Optional<CatalogoArticulos> articulo = this.articuloRepository.findById(idArticulo);
		
		if (!articulo.isPresent()) {
			throw new RuntimeException("No se encontró el id del articulo  => " + idArticulo);
		}
		
		List<CabmiArticulo> cabmiArticuloList = this.cabmiArticuloRepository.findByArticuloAndActivo(articulo.get(),true);
		
		if(!cabmiArticuloList.isEmpty() ) {
			listaResponse.addAll(cabmiArticuloList.stream().map(cabmiArticulo -> {
				return cabmiImpl.mapCabmi(cabmiArticulo.getCabmi());
			}).collect(Collectors.toList()));
		}
		
		return listaResponse;
		
		//return this.impl.mapCabmiArticulos(cabmiArticuloList);
		
	}

}
