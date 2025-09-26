package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.CategoriaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoColores;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import mx.gob.tabasco.sa.anuencia.data.model.PartidaSubCategoria;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoCategoriaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoColoresRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoImagenesRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoPartidaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PartidaCategoriaRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.CategoriaMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.CategoriaService;

@Service("categoriaServiceImpl")
@Transactional(readOnly = true)
public class CategoriaServiceImpl implements CategoriaService {

	@Autowired
	CatalogoCategoriaRepository catalogoCategoriaRepository;

	@Autowired
	CatalogoPartidaRepository catalogoPartidaRepository;

	@Autowired
	PartidaCategoriaRepository partidaCategoriaRepository;

	@Autowired
	CatalogoColoresRepository catalogoColoresRepository;

	@Autowired
	CatalogoImagenesRepository catalogoImagenRepository;

	CategoriaMapperImpl categoriaMapperImpl = new CategoriaMapperImpl();

	@Override
	public List<CategoriaDto> list() {
		// TODO Auto-generated method stub
		List<CategoriaDto> listaResponse = new ArrayList<>();
		List<CatalogoCategorias> listaConsulta = catalogoCategoriaRepository.findAll();

		if (!listaConsulta.isEmpty()) {
			listaResponse.addAll(categoriaMapperImpl.mapCategorias(listaConsulta));
		}

		return listaResponse;
	}

	@Override
	public List<CategoriaDto> listByPartida(Long idPartida) {
		// TODO Auto-generated method stub
		List<CategoriaDto> listaCategoriaByPartida = new ArrayList<>();
		List<CatalogoCategorias> listCategoria = new ArrayList<>(); 
		;
		Optional<CatalogoPartidas> partidaConsulta = catalogoPartidaRepository.findById(idPartida);

		if (!partidaConsulta.isPresent()) {
			throw new RuntimeException("No se encontró la partida -> " + idPartida);
		}

		List<PartidaSubCategoria> listaConsulta = partidaCategoriaRepository.findByPartida(partidaConsulta.get());
		
		if (!listaConsulta.isEmpty()) {
			HashMap< Long, CatalogoCategorias> map = new HashMap<>();
			
			listaConsulta.forEach(partidaSubCat ->{
				map.put(partidaSubCat.getSubcategorias().getCategoria().getId(), partidaSubCat.getSubcategorias().getCategoria());
			});
			
			Set<Entry<Long, CatalogoCategorias>> set  = map.entrySet();
			for(Entry<Long, CatalogoCategorias> entry : set) {
				if(entry.getValue().getActivo() == true) {
					listCategoria.add(entry.getValue());
				}
			}
		}
			

		if (!listaConsulta.isEmpty()) {
			listaCategoriaByPartida.addAll(listCategoria.stream().map(categoria -> {
				return categoriaMapperImpl.mapCategoria(categoria);
			}).collect(Collectors.toList()));
		}

		return listaCategoriaByPartida;
	}

	@Override
	@Transactional
	public CategoriaDto guardar(CategoriaDto categoria) {
		categoria.setActivo(Boolean.TRUE);
		CatalogoCategorias saveObj = this.catalogoCategoriaRepository.save(this.convertEntity(categoria));

		return this.categoriaMapperImpl.mapCategoria(saveObj);
	}

	@Override
	@Transactional
	public CategoriaDto actualizar(CategoriaDto categoria, Long id) {
		Optional<CatalogoCategorias> consultaCategoria = this.catalogoCategoriaRepository.findById(id);
		
		if(!consultaCategoria.isPresent()) {
			throw new RuntimeException("No se encontró el la categoria con el id  => " + id);
		}
		
		CatalogoCategorias saveObj = this.catalogoCategoriaRepository.save(this.convertEntity(categoria));

		return this.categoriaMapperImpl.mapCategoria(saveObj);
	}

	@Override
	public CategoriaDto eliminar(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public CategoriaDto getById(Long id) {

		Optional<CatalogoCategorias> catalogoCategoria = this.catalogoCategoriaRepository.findById(id);
		
		if(!catalogoCategoria.isPresent()) {
			throw new RuntimeException("No se encontró el la categoria con el id  => " + id);
		}
		
		return categoriaMapperImpl.mapCategoria(catalogoCategoria.get());
	}

	@Transactional
	public CatalogoCategorias convertEntity(CategoriaDto categoriaDto) {

		Optional<CatalogoColores> color = null;
		Optional<CatalogoImagenes> imagen = null;

		if (categoriaDto.getColorDto() != null && categoriaDto.getColorDto().getId() != null) {
			color = this.catalogoColoresRepository.findById(categoriaDto.getColorDto().getId());

			if (color == null) {
				throw new RuntimeException("No se encontró el id del color  => " + categoriaDto.getColorDto().getId());
			}
		}

		if (categoriaDto.getImagenDto() != null && categoriaDto.getImagenDto().getId() != null) {
			imagen = this.catalogoImagenRepository.findById(categoriaDto.getImagenDto().getId());

			if (imagen == null) {
				throw new RuntimeException("No se encontró el id de la imagen  => " + categoriaDto.getImagenDto().getId());
			}

		}

		return categoriaMapperImpl.populateCategoria(categoriaDto, color != null ? color.get() : null,
				imagen != null ? imagen.get() : null);
	}
	
	@Override
	@Transactional
	public CategoriaDto eliminarImagen(Long id) {
		
		CategoriaDto categoriaDto = this.getById(id);
		categoriaDto.setImagenDto(null);
		
		return this.actualizar(categoriaDto, id);
	}
}
