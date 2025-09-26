package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaLoteDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ArticuloDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CategoriaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.PartidaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ProyectoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.SubCategoriaDocumentoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.SubCategoriaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.UnidadMedidaDto;
import mx.gob.tabasco.sa.anuencia.service.CatalogoArticuloService;
import mx.gob.tabasco.sa.anuencia.service.SubCategoriaUnidadService;
import mx.gob.tabasco.sa.anuencia.service.impl.AnuenciaLoteServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.impl.CategoriaServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.impl.PartidaServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.impl.ProyectoServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.impl.SubCategoriaServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.impl.UnidadMedidaServiceImpl;

@RestController
@RequestMapping("/api/anuenciaLote")
public class AnuenciaLoteResource {

	@Autowired
	AnuenciaLoteServiceImpl anuenciaLoteServiceImpl;

	@Autowired
	CategoriaServiceImpl categoriaServiceImpl;

	@Autowired
	SubCategoriaServiceImpl subCategoriaServiceImpl;

	@Autowired
	UnidadMedidaServiceImpl unidadMedidaServiceImpl;
	
	@Autowired
	ProyectoServiceImpl proyectoServiceImpl;
	
	@Autowired
	PartidaServiceImpl partidaServiceImpl;
	
	@Autowired
	CatalogoArticuloService catalogoArticuloService;
	
	@Autowired
	SubCategoriaUnidadService subCategoriaUnidadService;	

	@GetMapping("/{id_anuencia_lote}")
	public AnuenciaLoteDto getAnuenciaLoteById(@PathVariable("id_anuencia_lote") long id_anuencia_lote) {
		return anuenciaLoteServiceImpl.getById(id_anuencia_lote);
	}

	@GetMapping("/lista/{id_anuencia}")
	public List<AnuenciaLoteDto> getAnuenciaLoteByAnuencia(@PathVariable("id_anuencia") long id_anuencia) {
		return anuenciaLoteServiceImpl.getByAnuencia(id_anuencia);
	}
	
	@PostMapping
	public AnuenciaLoteDto guardarAnuenciaLote(@RequestBody AnuenciaLoteDto anuenciaLoteDto) {

		return anuenciaLoteServiceImpl.guardar(anuenciaLoteDto);
	}

	@PutMapping("/{id_anuencia_lote}")
	public AnuenciaLoteDto actualizarAnuenciaLote(@PathVariable("id_anuencia_lote") long id_anuencia_lote,
			@RequestBody AnuenciaLoteDto anuenciaLoteDto) {

		return anuenciaLoteServiceImpl.actualizar(id_anuencia_lote, anuenciaLoteDto);
	}

	@DeleteMapping("/{id_anuencia_lote}")
	public void eliminarAnuenciaLote(@PathVariable("id_anuencia_lote") long id_anuencia_lote) {

		anuenciaLoteServiceImpl.eliminar(id_anuencia_lote);
	}

	@GetMapping("/categorias")
	public List<CategoriaDto> getCategorias() {
		return categoriaServiceImpl.list();
	}

	@GetMapping("/subCategorias")
	public List<SubCategoriaDto> getSubCategorias() {
		return subCategoriaServiceImpl.list();
	}
	
	@GetMapping("/subCategoriasByCategoria")
	public List<SubCategoriaDto> getSubCategoriasByCategoria(@RequestParam("idCategoria") Long idCategoria,
															 @RequestParam("idPartida") Long idPartida) {
		return subCategoriaServiceImpl.listByCategoria(idCategoria, idPartida);
	}

	@GetMapping("/articulosByPartida/{idPartida}")
	public List<ArticuloDto> getArticulosByPartida(@PathVariable("idPartida") Long idPartida) {
		return catalogoArticuloService.listByPartida(idPartida);
	}
	
	@GetMapping("/articulosByPartidaAndEntidad/{idPartida}/{ebsOracle}")
	public List<ArticuloDto> getArticulosByPartidaAndEntidad(@PathVariable("idPartida") Long idPartida,
															@PathVariable("ebsOracle") String ebsOracle) {
		return catalogoArticuloService.listByPartidaAndEbsOracle(idPartida, ebsOracle);
	}
	
	@GetMapping("/unidadesBySubCategoria/{idSubCategoria}")
	public List<UnidadMedidaDto> getUnidadesMedidaBySubCategoria(@PathVariable("idSubCategoria") Long idSubCategoria){		
		return subCategoriaUnidadService.listBySubCategoriaAndActivo(idSubCategoria);
	}
	
	@GetMapping("/unidades_medida")
	public List<UnidadMedidaDto> getUnidadesMedida() {
		return unidadMedidaServiceImpl.list();
	}
	
	@GetMapping("/proyectos/{id_entidad}")
	public List<ProyectoDto> getProyectos(@PathVariable("id_entidad") long id_entidad) {
		return proyectoServiceImpl.list(id_entidad);
	}
	
	@GetMapping("/partidasByProyecto")
	public List<PartidaDto> getPartidasByProyecto(@RequestParam("idProyecto") Long idProyecto) {
		return partidaServiceImpl.listByProyecto(idProyecto);
	}
	
	@PutMapping("/move/{id_anuencia}/{id_anuencia_lote}")
	public boolean move(@PathVariable("id_anuencia") long id_anuencia, @PathVariable("id_anuencia_lote") long id_anuencia_lote,
			@RequestBody String direccion) {

		return anuenciaLoteServiceImpl.move(id_anuencia, id_anuencia_lote, direccion);
	}
	
	@PutMapping("/moveTo/{id_anuencia}/{id_anuencia_lote}")
	public boolean moveTo(@PathVariable("id_anuencia") long id_anuencia, @PathVariable("id_anuencia_lote") long id_anuencia_lote,
			@RequestBody String direccion, @RequestParam("moverHasta") long moverHasta) {

		return anuenciaLoteServiceImpl.moveTo(id_anuencia, id_anuencia_lote, moverHasta, direccion);
	}
	
	@GetMapping("/getByIdSubCatDoc/{id_sub_cat_doc}")
	public SubCategoriaDocumentoDto getDocumento(@PathVariable("id_sub_cat_doc") Long id_sub_cat_doc) {
		return subCategoriaServiceImpl.getByIdSubCatDocumento(id_sub_cat_doc);
	}
	
	@GetMapping("/validarDocSubcategoria/{id_anuencia}")
	public boolean validarDocSubcategoria(@PathVariable("id_anuencia") long id_anuencia) {

		return anuenciaLoteServiceImpl.validarDocLote(id_anuencia);
	}
	

	@GetMapping("/validarConCopia")
	public boolean validarDocSubcategoria(@RequestParam("usuario") String usuario) {

		return anuenciaLoteServiceImpl.validarConCopia(usuario);
	}
	
	@GetMapping("/categoriasByPartida/{id_partida}")
	public List<CategoriaDto> getCategoriasByPartida(@PathVariable("id_partida") long id_partida) {
		return categoriaServiceImpl.listByPartida(id_partida);
	}

}
