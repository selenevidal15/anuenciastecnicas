package mx.gob.tabasco.sa.anuencia.mapper.impl;

import static mx.gob.tabasco.sa.anuencia.data.model.EstatusObservacion.ENVIADA;
import static mx.gob.tabasco.sa.anuencia.data.model.EstatusObservacion.REGISTRADA;
import static mx.gob.tabasco.sa.anuencia.data.model.EstatusObservacion.REVISADA;
import static mx.gob.tabasco.sa.anuencia.data.model.EstatusObservacion.SOLVENTADA;

import java.util.Date;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaObservacionPaqueteDto;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaLote;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacion;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacionPaquete;
import mx.gob.tabasco.sa.anuencia.data.model.EstatusObservacion;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.TablaColumna;
import mx.gob.tabasco.sa.anuencia.data.model.TipoObservacion;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.mapper.AnuenciaObservacionMapper;

@Component
public class AnuenciaObservacionMapperImpl implements AnuenciaObservacionMapper {

	@Autowired
	TipoObservacionMapperImpl tipoObservacionMapper = new TipoObservacionMapperImpl();

	@Override
	public AnuenciaObservacion populateAnuenciaObservacion(AnuenciaObservacionDto anuenciaObservacionDto,
			TablaColumna tablaColumna, Anuencia anuencia, AnuenciaLote anuenciaLote,
			AnuenciaDocumento anuenciaDocumento, AnuenciaObservacionPaquete paqueteObservacion, User usuarioRegistro,
			User userDatoFinal, SubCategoriaDocumento subCatDocumento, TipoObservacion tipo,
			EstatusObservacion estatusObservacion, User usuarioApruebaRechaza) {

		AnuenciaObservacion anuenciaObservacion = new AnuenciaObservacion();

		BeanUtils.copyProperties(anuenciaObservacionDto, anuenciaObservacion);
		anuenciaObservacion.setTablaColumna(tablaColumna);
		anuenciaObservacion.setAnuencia(anuencia != null ? anuencia : null);
		anuenciaObservacion.setAnuenciaDocumento(anuenciaDocumento != null ? anuenciaDocumento : null);
		anuenciaObservacion.setAnuenciaLote(anuenciaLote != null ? anuenciaLote : null);
		anuenciaObservacion.setSubCatDocumento(subCatDocumento != null ? subCatDocumento : null);
		anuenciaObservacion.setTipoObservacion(tipo != null ? tipo : null);
		anuenciaObservacion.setEstatusObservacion(estatusObservacion != null ? estatusObservacion : null);
		anuenciaObservacion.setUsuarioApruebaRechaza(usuarioApruebaRechaza!= null ? usuarioApruebaRechaza: null);
		
		anuenciaObservacion.setFechaRegistro(anuenciaObservacion.getFechaRegistro() != null ? anuenciaObservacion.getFechaRegistro() : new Date());
		anuenciaObservacion.setAnuenciaObservacionPaquete(paqueteObservacion);
		anuenciaObservacion.setUsuarioRegistro(usuarioRegistro);
		anuenciaObservacion.setJustificacion(anuenciaObservacionDto.getJustificacion());
		anuenciaObservacion.setDatoFinal(anuenciaObservacionDto.getDatoFinal());
		anuenciaObservacion.setFechaDatoFinal(anuenciaObservacion.getFechaDatoFinal());
		anuenciaObservacion.setUsuarioDatoFinal(userDatoFinal);

		return anuenciaObservacion;
	}

	@Override
	public AnuenciaObservacionDto mapAnuenciaObservacion(AnuenciaObservacion anuenciaObservacion) {
		AnuenciaObservacionDto anuenciaObservacionDto = new AnuenciaObservacionDto();

		BeanUtils.copyProperties(anuenciaObservacion, anuenciaObservacionDto);
		anuenciaObservacionDto.setIdTablaColumna(anuenciaObservacion.getTablaColumna().getId());

		anuenciaObservacionDto.setIdAnuencia(anuenciaObservacion.getAnuencia() != null ? anuenciaObservacion.getAnuencia().getId() : null);
		anuenciaObservacionDto.setIdAnuenciaLote(anuenciaObservacion.getAnuenciaLote() != null ? anuenciaObservacion.getAnuenciaLote().getId() : null);
		anuenciaObservacionDto.setIdAnuenciaDocumento(anuenciaObservacion.getAnuenciaDocumento() != null ? anuenciaObservacion.getAnuenciaDocumento().getId(): null);
		anuenciaObservacionDto.setIdSubCatDocumento(anuenciaObservacion.getSubCatDocumento() != null ? anuenciaObservacion.getSubCatDocumento().getId(): null);

		anuenciaObservacionDto.setIdPaqueteObservacion(anuenciaObservacion.getAnuenciaObservacionPaquete().getId());
		anuenciaObservacionDto.setUsuarioRegistro(anuenciaObservacion.getUsuarioRegistro().getUsuario());
		anuenciaObservacionDto.setJustificacion(anuenciaObservacion.getJustificacion());
		anuenciaObservacionDto.setFechaRegistro(anuenciaObservacion.getFechaRegistro());
		anuenciaObservacionDto.setModulo(anuenciaObservacion.getTablaColumna().getTabla().getCodigo());
		anuenciaObservacionDto.setNombreColumna(anuenciaObservacion.getTablaColumna().getColumna());
		anuenciaObservacionDto.setEtiquetaColumna(anuenciaObservacion.getTablaColumna().getEtiqueta());
		anuenciaObservacionDto.setFechaDatoFinal(anuenciaObservacion.getFechaDatoFinal());
		anuenciaObservacionDto.setUsuarioDatoFinal(anuenciaObservacion.getUsuarioDatoFinal() != null ? anuenciaObservacion.getUsuarioDatoFinal().getUsuario() : null);

		if (anuenciaObservacion.getAnuenciaLote() != null) {
			anuenciaObservacionDto.setNumeroLote(anuenciaObservacion.getAnuenciaLote().getNumeroLote().toString());
		}

		if (anuenciaObservacion.getSubCatDocumento() != null) {
			anuenciaObservacionDto.setPivoteIdLote(anuenciaObservacion.getSubCatDocumento().getAnuenciaLote().getId());
		}

		if(anuenciaObservacion.getEstatusObservacion() != null) {
			anuenciaObservacionDto.setCodigoEstatusObservacion(anuenciaObservacion.getEstatusObservacion().getCodigo());
			anuenciaObservacionDto.setSalidaEstatusObservacion(anuenciaObservacion.getEstatusObservacion().getFormatoSalida());
		}
		
		if(anuenciaObservacion.getUsuarioApruebaRechaza() != null) {
			anuenciaObservacionDto.setUsuarioApruebaRechaza(anuenciaObservacion.getUsuarioApruebaRechaza().getUsuario());
		}
		
		if(anuenciaObservacion.getUsuarioApruebaRechaza() != null) {
			anuenciaObservacionDto.setNombreApruebaRechaza(anuenciaObservacion.getUsuarioApruebaRechaza().getNombreCompleto());
		}
		
		if(anuenciaObservacion.getUsuarioDatoFinal() != null) {
			anuenciaObservacionDto.setNombreDatoFinal(anuenciaObservacion.getUsuarioDatoFinal().getNombreCompleto());
		}
		
		if(anuenciaObservacion.getUsuarioRegistro() != null) {
			anuenciaObservacionDto.setNombreUsuarioRegistro(anuenciaObservacion.getUsuarioRegistro().getNombreCompleto());
		}
		
		anuenciaObservacionDto.setTipoObservacion(tipoObservacionMapper.mapTipoObservacion(anuenciaObservacion.getTipoObservacion()));

		return anuenciaObservacionDto;
	}

	/**
	 * Servicio de mapper para las observaciones de paquete.
	 */
	@Override
	public AnuenciaObservacionPaqueteDto mapAnuenciaObservacionPaquete(
			AnuenciaObservacionPaquete anuenciaObservacionPaquete) {

		AnuenciaObservacionPaqueteDto dtoPaqueteObservacion = new AnuenciaObservacionPaqueteDto();

		BeanUtils.copyProperties(anuenciaObservacionPaquete, dtoPaqueteObservacion);

		dtoPaqueteObservacion.setEstatusPaquete(anuenciaObservacionPaquete.getEstatusObservacion().getCodigo());
		dtoPaqueteObservacion.setFormatoSalidaEstatus(anuenciaObservacionPaquete.getEstatusObservacion().getFormatoSalida());
		dtoPaqueteObservacion.setFechaRegistro(anuenciaObservacionPaquete.getFechaRegistro());
		dtoPaqueteObservacion.setFechaEnvio(anuenciaObservacionPaquete.getFechaEnvio() != null ? anuenciaObservacionPaquete.getFechaEnvio() : null);
		dtoPaqueteObservacion.setFechaSolventa(anuenciaObservacionPaquete.getFechaSolventa() != null ? anuenciaObservacionPaquete.getFechaSolventa() : null);
		dtoPaqueteObservacion.setFechaAprueba(anuenciaObservacionPaquete.getFechaAprueba() != null ? anuenciaObservacionPaquete.getFechaAprueba() : null);

		dtoPaqueteObservacion.setUsuarioRegistro(anuenciaObservacionPaquete.getUsuarioRegistro() != null ? anuenciaObservacionPaquete.getUsuarioRegistro().getUsuario() : null);
		dtoPaqueteObservacion.setUsuarioEnvio(anuenciaObservacionPaquete.getUsuarioEnvio() != null? anuenciaObservacionPaquete.getUsuarioEnvio().getUsuario(): null);
		dtoPaqueteObservacion.setUsuarioSolventa(anuenciaObservacionPaquete.getUsuarioSolventa() != null ? anuenciaObservacionPaquete.getUsuarioSolventa().getUsuario() : null);
		dtoPaqueteObservacion.setUsuarioAprueba(anuenciaObservacionPaquete.getUsuarioAprueba() != null ? anuenciaObservacionPaquete.getUsuarioAprueba().getUsuario() : null);
		dtoPaqueteObservacion.setIdAnuencia(anuenciaObservacionPaquete.getAnuencia().getId());
		
		if(anuenciaObservacionPaquete.getUsuarioAprueba() != null) {
			dtoPaqueteObservacion.setNombreAprueba(anuenciaObservacionPaquete.getUsuarioAprueba().getNombreCompleto());
		}

		if(anuenciaObservacionPaquete.getUsuarioEnvio() != null) {
			dtoPaqueteObservacion.setNombreUsuarioEnvio(anuenciaObservacionPaquete.getUsuarioEnvio().getNombreCompleto());
		}
		
		if(anuenciaObservacionPaquete.getUsuarioRegistro() != null) {
			dtoPaqueteObservacion.setNombreUsuarioRegistro(anuenciaObservacionPaquete.getUsuarioRegistro().getNombreCompleto());
		}
		
		if(anuenciaObservacionPaquete.getUsuarioSolventa() != null) {
			dtoPaqueteObservacion.setNombreSolventa(anuenciaObservacionPaquete.getUsuarioSolventa().getNombreCompleto());
		}
		
		return dtoPaqueteObservacion;
	}

	@Override
	public AnuenciaObservacionPaquete populateAnuenciaObservacionPaquete(
			AnuenciaObservacionPaqueteDto observacionPaquete, Anuencia anuencia, User registra, User envia,
			User solventa, User aprueba, EstatusObservacion estatus) {

		AnuenciaObservacionPaquete anuenciaObservacionPaquete = new AnuenciaObservacionPaquete();
		BeanUtils.copyProperties(observacionPaquete, anuenciaObservacionPaquete);

		anuenciaObservacionPaquete.setFechaRegistro(observacionPaquete.getFechaRegistro());
		anuenciaObservacionPaquete.setUsuarioRegistro(registra);

		anuenciaObservacionPaquete.setFechaSolventa(observacionPaquete.getFechaSolventa());
		anuenciaObservacionPaquete.setUsuarioSolventa(solventa);

		anuenciaObservacionPaquete.setFechaEnvio(observacionPaquete.getFechaEnvio());
		anuenciaObservacionPaquete.setUsuarioEnvio(envia);

		anuenciaObservacionPaquete.setFechaAprueba(observacionPaquete.getFechaAprueba());
		anuenciaObservacionPaquete.setUsuarioEnvio(aprueba);

		if (observacionPaquete.getEstatusPaquete() != null && observacionPaquete.getEstatusPaquete().equals(REGISTRADA)) {
			anuenciaObservacionPaquete.setFechaRegistro(new Date());
			anuenciaObservacionPaquete.setUsuarioRegistro(registra);
		}

		if (observacionPaquete.getEstatusPaquete() != null && observacionPaquete.getEstatusPaquete().equals(SOLVENTADA)) {
			anuenciaObservacionPaquete.setFechaSolventa(new Date());
			anuenciaObservacionPaquete.setUsuarioSolventa(solventa);
		}

		if (observacionPaquete.getEstatusPaquete() != null && observacionPaquete.getEstatusPaquete().equals(ENVIADA)) {
			anuenciaObservacionPaquete.setFechaEnvio(new Date());
			anuenciaObservacionPaquete.setUsuarioEnvio(envia);
		}

		if (observacionPaquete.getEstatusPaquete() != null && observacionPaquete.getEstatusPaquete().equals(REVISADA)) {
			anuenciaObservacionPaquete.setFechaAprueba(new Date());
			anuenciaObservacionPaquete.setUsuarioAprueba(aprueba);
		}

		anuenciaObservacionPaquete.setEstatusObservacion(estatus);
		anuenciaObservacionPaquete.setAnuencia(anuencia);

		return anuenciaObservacionPaquete;
	}

}
