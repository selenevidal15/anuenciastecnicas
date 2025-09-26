package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.SubCategoriaUnidadDto;
import mx.gob.tabasco.sa.anuencia.data.dto.UnidadMedidaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoSubCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoUnidadMedida;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaUnidadMedida;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoSubCategoriaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoUnidadMedidaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.SubCategoriaUnidadRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.SubCategoriaUnidadMapperImpl;
import mx.gob.tabasco.sa.anuencia.mapper.impl.UnidadMedidaMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.SubCategoriaUnidadService;

@Service("subCategoriaUnidadServiceImpl")
@Transactional(readOnly = true)
public class SubCategoriaUnidadServiceImpl implements SubCategoriaUnidadService{
	
	@Autowired
	CatalogoSubCategoriaRepository catalogoSubCategoriaRepository;
	
	@Autowired
	SubCategoriaUnidadRepository subCategoriaUnidadRepository;
	
	@Autowired
	private CatalogoUnidadMedidaRepository catalogoUnidadMedidaRepository;
	
	SubCategoriaUnidadMapperImpl impl = new SubCategoriaUnidadMapperImpl();
	
	@Autowired
	private UnidadMedidaMapperImpl unidadMedidaMapperImpl = new UnidadMedidaMapperImpl();
	
	@Override
	@Transactional
	public SubCategoriaUnidadDto guardar(SubCategoriaUnidadDto subcategoriaUnidad) {
		subcategoriaUnidad.setActivo(Boolean.TRUE);		
		SubCategoriaUnidadMedida saveObj = this.subCategoriaUnidadRepository.save(this.convertEntity(subcategoriaUnidad));
		return this.impl.mapUnidadSubCategoria(saveObj);
	}
	
	@Override
	@Transactional
	public SubCategoriaUnidadDto actualizar(SubCategoriaUnidadDto subcategoriaUnidad, Long id){
		Optional<SubCategoriaUnidadMedida> consulta = this.subCategoriaUnidadRepository.findById(id);
		if (!consulta.isPresent()) {
			throw new RuntimeException("No se encontró la Unidad Categoría con el id: " + id);
		}
		SubCategoriaUnidadMedida saveObj = this.subCategoriaUnidadRepository.save(this.convertEntity(subcategoriaUnidad));
		return this.impl.mapUnidadSubCategoria(saveObj);
	}
	
	@Transactional
	private SubCategoriaUnidadMedida convertEntity(SubCategoriaUnidadDto subcategoriaUnidadDto) {
		
		Optional<CatalogoUnidadMedida> unidadMedida = null;
		Optional<CatalogoSubCategorias> subCategoria = null;
		
		if (subcategoriaUnidadDto.getUnidadMedidaDto() != null && subcategoriaUnidadDto.getUnidadMedidaDto().getId() != null) {			
			unidadMedida = this.catalogoUnidadMedidaRepository.findById(subcategoriaUnidadDto.getUnidadMedidaDto().getId());		
		}
		
		if (subcategoriaUnidadDto.getSubCategoriaDto() != null && subcategoriaUnidadDto.getSubCategoriaDto().getId() != null) {
			subCategoria = this.catalogoSubCategoriaRepository.findById(subcategoriaUnidadDto.getSubCategoriaDto().getId());
		
		}
		
		if (subcategoriaUnidadDto != null && subcategoriaUnidadDto.getId() == null) {		
			Optional<SubCategoriaUnidadMedida> validExistencia = this.subCategoriaUnidadRepository
					.findBySubcategoriaAndUnidaMedida(subCategoria.get(), unidadMedida.get());
			
			if (validExistencia.isPresent()) {				
				throw new RuntimeException("La relación ya existe.");
			}
			
		}
		
				
		return impl.populatePartidaSubCategoria(subcategoriaUnidadDto, unidadMedida != null ? unidadMedida.get() : null,
				 subCategoria != null ? subCategoria.get() : null);
		
	}
	
	@Override
	public List<SubCategoriaUnidadDto> list(Long idSubCategoria) {
		
		List<SubCategoriaUnidadDto> listaResponse = new ArrayList<>();

		Optional<CatalogoSubCategorias> consultasubCategoria = this.catalogoSubCategoriaRepository.findById(idSubCategoria);

		if (!consultasubCategoria.isPresent()) {
			throw new RuntimeException("No se encontró la subCategoría con el id: " + idSubCategoria);
		}

		List<SubCategoriaUnidadMedida> listaConsulta = subCategoriaUnidadRepository.findBySubcategoria(consultasubCategoria.get());

		listaResponse = impl.mapUnidadesSubCategoria(listaConsulta);
						
		return listaResponse;
	}
	
	@Override
	public List<UnidadMedidaDto> listBySubCategoriaAndActivo(Long idSubCategoria) {
		
		List<SubCategoriaUnidadDto> listaResponse = new ArrayList<>();

		Optional<CatalogoSubCategorias> consultasubCategoria = this.catalogoSubCategoriaRepository.findById(idSubCategoria);

		if (!consultasubCategoria.isPresent()) {
			throw new RuntimeException("No se encontró la subCategoría con el id: " + idSubCategoria);
		}

		//List<SubCategoriaUnidadMedida> listaConsulta = subCategoriaUnidadRepository.findBySubcategoriaAndActivo(consultasubCategoria.get(), true);
		List<SubCategoriaUnidadMedida> listaConsulta = subCategoriaUnidadRepository.findBySubcategoria(consultasubCategoria.get());

		listaResponse = impl.mapUnidadesSubCategoria(listaConsulta);
				
		List<CatalogoUnidadMedida> listaUnidad = new ArrayList<>();
		List<UnidadMedidaDto> unidadMedidaDtos = new ArrayList<UnidadMedidaDto>();
		
		for (SubCategoriaUnidadMedida item : listaConsulta){		
				listaUnidad.add(item.getUnidaMedida());		
		}
		
		if (!listaUnidad.isEmpty()) {
			unidadMedidaDtos = unidadMedidaMapperImpl.mapUnidadesMedida(listaUnidad);
		}
		//return listaResponse;		
		return unidadMedidaDtos;
	}
	
	@Override
	public List<SubCategoriaUnidadDto> listBySubCategoriaAndActivo2(Long idSubCategoria) {
		
		List<SubCategoriaUnidadDto> listaResponse = new ArrayList<>();

		Optional<CatalogoSubCategorias> consultasubCategoria = this.catalogoSubCategoriaRepository.findById(idSubCategoria);

		if (!consultasubCategoria.isPresent()) {
			throw new RuntimeException("No se encontró la subCategoría con el id: " + idSubCategoria);
		}

		//List<SubCategoriaUnidadMedida> listaConsulta = subCategoriaUnidadRepository.findBySubcategoriaAndActivo(consultasubCategoria.get(), true);
		List<SubCategoriaUnidadMedida> listaConsulta = subCategoriaUnidadRepository.findBySubcategoria(consultasubCategoria.get());

		listaResponse = impl.mapUnidadesSubCategoria(listaConsulta);			
		
		return listaResponse;
		
	}
	
	
	@Override
	@Transactional
	public void eliminarUnidadSubCategoria(Long id) {
		Optional<SubCategoriaUnidadMedida> consulta = this.subCategoriaUnidadRepository.findById(id);
		if (!consulta.isPresent()) {
			throw new RuntimeException("No se encontró la Unidad SubCategoría con el id: " + id);
		}
		subCategoriaUnidadRepository.delete(consulta.get());
	}
}
