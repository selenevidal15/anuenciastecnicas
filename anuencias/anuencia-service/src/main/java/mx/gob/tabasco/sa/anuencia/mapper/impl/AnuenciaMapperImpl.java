package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoAreaAdministrativaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoEntidadesDto;
import mx.gob.tabasco.sa.anuencia.data.dto.EstatusAnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.TipoAnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoAreaAdministrativa;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoEntidades;
import mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia;
import mx.gob.tabasco.sa.anuencia.data.model.Proceso;
import mx.gob.tabasco.sa.anuencia.data.model.TipoAnuencia;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.mapper.AnuenciaMapper;

@Component
public class AnuenciaMapperImpl implements AnuenciaMapper {

	private ProcesoMapperImpl procesoMapperImpl = new ProcesoMapperImpl();

	@Override
	public AnuenciaDto mapAnuencia(Anuencia anuencia) {
		AnuenciaDto anuenciaDto = new AnuenciaDto();
		
		EstatusAnuenciaDto estatusAnuenciaDto = new EstatusAnuenciaDto();
		estatusAnuenciaDto.setId(anuencia.getEstatusAnuencia().getId());
		estatusAnuenciaDto.setCodigo(anuencia.getEstatusAnuencia().getCodigo());
		estatusAnuenciaDto.setFormatoSalida(anuencia.getEstatusAnuencia().getFormatoSalida());

		TipoAnuenciaDto tipoAnuenciaDto = new TipoAnuenciaDto();
		tipoAnuenciaDto.setId(anuencia.getTipoAnuencia().getId());
		tipoAnuenciaDto.setCodigo(anuencia.getTipoAnuencia().getCodigo());
		tipoAnuenciaDto.setFormatoSalida(anuencia.getTipoAnuencia().getFormatoSalida());

		CatalogoEntidadesDto catalogoEntidadesDto = new CatalogoEntidadesDto();
		catalogoEntidadesDto.setId(anuencia.getCatalogoEntidade().getId());
		catalogoEntidadesDto.setCodigo(anuencia.getCatalogoEntidade().getCodigo());
		catalogoEntidadesDto.setFormatoSalida(anuencia.getCatalogoEntidade().getFormatoSalida());
		catalogoEntidadesDto.setEbsOracle(anuencia.getCatalogoEntidade().getEbsOracle());
		
		CatalogoAreaAdministrativaDto catalogoAreaAdministrativaDto = new CatalogoAreaAdministrativaDto();
		catalogoAreaAdministrativaDto.setId(anuencia.getCatalogoAreaAdministrativa().getId());
		catalogoAreaAdministrativaDto.setCodigo(anuencia.getCatalogoAreaAdministrativa().getCodigo());
		catalogoAreaAdministrativaDto.setFormatoSalida(anuencia.getCatalogoAreaAdministrativa().getFormatoSalida());

		BeanUtils.copyProperties(anuencia, anuenciaDto);

		if (anuencia.getProceso() != null) {			
			anuenciaDto.setProceso(procesoMapperImpl.mapProceso(anuencia.getProceso()));
		}
		
		anuenciaDto.setEstatusAnuenciaDto(estatusAnuenciaDto);
		anuenciaDto.setTipoAnuenciaDto(tipoAnuenciaDto);
		anuenciaDto.setCatalogoEntidadesDto(catalogoEntidadesDto);
		anuenciaDto.setCatalogoAreaAdministrativaDto(catalogoAreaAdministrativaDto);
		
		if (anuencia.getUsuarioEnlace() != null) {
			anuenciaDto.setUsuarioEnlace(anuencia.getUsuarioEnlace().getUsuario());
		}

		anuenciaDto.setUsuarioSolicitante(anuencia.getUsuarioSolicitante().getUsuario());

		if (anuencia.getUsuarioAutorizaAnuencia() != null) {
			anuenciaDto.setUsuarioAutorizaAnuencia(anuencia.getUsuarioAutorizaAnuencia().getUsuario());
		}

		if (anuencia.getUsuarioValidaAnuencia() != null) {
			anuenciaDto.setUsusarioValidaAnuencia(anuencia.getUsuarioValidaAnuencia().getUsuario());
		}		
		return anuenciaDto;
	}

	@Override
	public List<AnuenciaDto> mapListAnuencia(List<Anuencia> anuencias) {
		List<AnuenciaDto> anuenciaDtos = new ArrayList<>();

		anuencias.forEach(anuencia -> {
			anuenciaDtos.add(this.mapAnuencia(anuencia));
		});

		return anuenciaDtos;
	}

	@Override
	public List<CatalogoEntidadesDto> mapListEntidades(List<CatalogoEntidades> catalogoEntidades) {
		List<CatalogoEntidadesDto> catalogoEntidadesDtos = new ArrayList<>();

		catalogoEntidades.forEach(catEntidad -> {
			CatalogoEntidadesDto catalogoEntidadesDto = new CatalogoEntidadesDto();

			BeanUtils.copyProperties(catEntidad, catalogoEntidadesDto);

			catalogoEntidadesDtos.add(catalogoEntidadesDto);
		});

		return catalogoEntidadesDtos;
	}

	@Override
	public List<CatalogoAreaAdministrativaDto> mapListCatAreaAdmin(
			List<CatalogoAreaAdministrativa> catalogoAreaAdministrativas) {
		List<CatalogoAreaAdministrativaDto> caAreaAdministrativaDtos = new ArrayList<>();

		catalogoAreaAdministrativas.forEach(catAdminAdmin -> {
			CatalogoAreaAdministrativaDto catalogoAreaAdministrativaDto = new CatalogoAreaAdministrativaDto();

			BeanUtils.copyProperties(catAdminAdmin, catalogoAreaAdministrativaDto);

			caAreaAdministrativaDtos.add(catalogoAreaAdministrativaDto);
		});

		return caAreaAdministrativaDtos;
	}

	@Override
	public List<TipoAnuenciaDto> mapListTipoAnuencia(List<TipoAnuencia> tipoAnuencias) {
		List<TipoAnuenciaDto> tipoAnuenciaDtos = new ArrayList<>();

		tipoAnuencias.forEach(tipoAnuencia -> {
			TipoAnuenciaDto tipoAnuenciaDto = new TipoAnuenciaDto();

			BeanUtils.copyProperties(tipoAnuencia, tipoAnuenciaDto);

			tipoAnuenciaDtos.add(tipoAnuenciaDto);
		});

		return tipoAnuenciaDtos;
	}

	@Override
	public Anuencia populateAnuencia(AnuenciaDto anuenciaDto, Proceso proceso, EstatusAnuencia estatusAnuencia,
			TipoAnuencia tipoAnuencia, CatalogoEntidades catEntidades,
			CatalogoAreaAdministrativa catalogoAreaAdministrativa, User usuarioEnlace, User usuarioSolicita,
			User usuarioAutoriza, User usuarioValida) {
		Anuencia anuencia = new Anuencia();
		BeanUtils.copyProperties(anuenciaDto, anuencia);

		anuencia.setProceso(proceso);
		anuencia.setEstatusAnuencia(estatusAnuencia);
		anuencia.setTipoAnuencia(tipoAnuencia);
		anuencia.setCatalogoEntidade(catEntidades);
		anuencia.setCatalogoAreaAdministrativa(catalogoAreaAdministrativa);
		anuencia.setUsuarioEnlace(usuarioEnlace);
		anuencia.setUsuarioSolicitante(usuarioSolicita);
		anuencia.setUsuarioAutorizaAnuencia(usuarioAutoriza);
		anuencia.setUsuarioValidaAnuencia(usuarioValida);

		return anuencia;
	}

	@Override
	public List<EstatusAnuenciaDto> mapListEstatusAnuencia(List<EstatusAnuencia> estatusAnuencias) {
		List<EstatusAnuenciaDto> estatusAnuenciaDtos = new ArrayList<>();

		estatusAnuencias.forEach(estatus -> {
			EstatusAnuenciaDto estatusDto = new EstatusAnuenciaDto();

			BeanUtils.copyProperties(estatus, estatusDto);

			estatusAnuenciaDtos.add(estatusDto);
		});

		return estatusAnuenciaDtos;
	}

}
