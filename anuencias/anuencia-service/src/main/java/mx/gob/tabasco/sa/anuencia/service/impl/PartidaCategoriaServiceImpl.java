package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.PartidaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.PartidaSubCategoriaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoSubCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.PartidaSubCategoria;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoCategoriaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoPartidaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoSubCategoriaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PartidaCategoriaRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.PartidaCategoriaMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.PartidaCategoriaService;

@Service("partidaCategoriaServiceImpl")
@Transactional(readOnly = true)
public class PartidaCategoriaServiceImpl implements PartidaCategoriaService {

	@Autowired
	CatalogoPartidaRepository catalogoPartidaRepository;

	@Autowired
	CatalogoCategoriaRepository catalogoCategoriaRepository;

	@Autowired
	PartidaCategoriaRepository partidaCategoriaRepository;
	
	@Autowired
	CatalogoSubCategoriaRepository catalogoSubCategoriaRepository;

	PartidaCategoriaMapperImpl impl = new PartidaCategoriaMapperImpl();

	@Override
	@Transactional
	public PartidaSubCategoriaDto guardar(PartidaSubCategoriaDto partida) {
		partida.setActivo(Boolean.TRUE);
		PartidaSubCategoria saveObj = this.partidaCategoriaRepository.save(this.convertEntity(partida));

		return this.impl.mapPartidaCategoria(saveObj);
	}

	@Override
	@Transactional
	public PartidaSubCategoriaDto actualizar(PartidaSubCategoriaDto partida, Long id) {
		
		Optional<PartidaSubCategoria> consultaPartidaCategoria = this.partidaCategoriaRepository.findById(id);

		if (!consultaPartidaCategoria.isPresent()) {
			throw new RuntimeException("No se encontró la Partida Categoría con el id: " + id);
		}
				
		PartidaSubCategoria saveObj = this.partidaCategoriaRepository.save(this.convertEntity(partida));
		
		return this.impl.mapPartidaCategoria(saveObj);
	}

	@Override
	@Transactional
	public PartidaSubCategoriaDto eliminar(Long id) {
		return null;
	}

	@Override
	public PartidaSubCategoriaDto getById(Long id) {

		Optional<PartidaSubCategoria> consultaPartidaCategoria = this.partidaCategoriaRepository.findById(id);

		if (!consultaPartidaCategoria.isPresent()) {
			throw new RuntimeException("No se encontró la Partida Categoría con el id: " + id);
		}

		return this.impl.mapPartidaCategoria(consultaPartidaCategoria.get());
	}

	@Override
	public List<PartidaSubCategoriaDto> list(Long idSubCategoria) {
		
		List<PartidaSubCategoriaDto> listaResponse = new ArrayList<>();

		Optional<CatalogoSubCategorias> consultasubCategoria = this.catalogoSubCategoriaRepository.findById(idSubCategoria);

		if (!consultasubCategoria.isPresent()) {
			throw new RuntimeException("No se encontró la subCategoría con el id: " + idSubCategoria);
		}

		List<PartidaSubCategoria> listaConsulta = partidaCategoriaRepository.findBysubcategorias(consultasubCategoria.get());

		listaResponse = impl.mapPartidasCategorias(listaConsulta);
						
		return listaResponse;
	}

	@Transactional
	private PartidaSubCategoria convertEntity(PartidaSubCategoriaDto partidaDto) {
		Optional<CatalogoPartidas> partida = null;
		Optional<CatalogoSubCategorias> subCategoria = null;
		
		if (partidaDto.getPartidaDto() != null && partidaDto.getPartidaDto().getId() != null) {
			partida = this.catalogoPartidaRepository.findById(partidaDto.getPartidaDto().getId());
		}

		if (partidaDto.getSubCategoriaDto() != null && partidaDto.getSubCategoriaDto().getId() != null) {
			
			subCategoria = this.catalogoSubCategoriaRepository.findById(partidaDto.getSubCategoriaDto().getId());
		}
		

		if (partidaDto != null && partidaDto.getId() == null) {

			Optional<PartidaSubCategoria> validExistencia = this.partidaCategoriaRepository
					.findBySubcategoriasAndPartida(subCategoria.get(), partida.get());
			

			if (validExistencia.isPresent()) {
				throw new RuntimeException("La relación ya existe.");
			}
		}
		
		return impl.populatePartidaSubCategoria(partidaDto, partida != null ? partida.get() : null,
				subCategoria != null ? subCategoria.get() : null);
	}
	
	
	@Override
	@Transactional
	public void eliminarPartidaCategoria(Long id) {
		
		Optional<PartidaSubCategoria> consultaPartidaCategoria = this.partidaCategoriaRepository.findById(id);

		if (!consultaPartidaCategoria.isPresent()) {
			throw new RuntimeException("No se encontró la Partida Categoría con el id: " + id);
		}
		
		
		this.partidaCategoriaRepository.delete(consultaPartidaCategoria.get());
	}

}
