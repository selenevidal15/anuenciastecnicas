package mx.gob.tabasco.sa.anuencia.mapper;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaObservacionPaqueteDto;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaLote;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacion;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacionPaquete;
import mx.gob.tabasco.sa.anuencia.data.model.EstatusObservacion;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.TablaColumna;
import mx.gob.tabasco.sa.anuencia.data.model.TipoObservacion;

public interface AnuenciaObservacionMapper {
	AnuenciaObservacion populateAnuenciaObservacion(AnuenciaObservacionDto anuenciaObservacionDto,
			TablaColumna tablaColumna, Anuencia anuencia, AnuenciaLote anueniaLote,
			AnuenciaDocumento anuenciaDocuumento, AnuenciaObservacionPaquete paqueteObservacion, User usuarioRegistro,
			User usuarioDatoFinal, SubCategoriaDocumento catDocumento, TipoObservacion tipo,
			EstatusObservacion estatusObservacion,User usuarioApruebaRecahza);

	AnuenciaObservacionDto mapAnuenciaObservacion(AnuenciaObservacion anuenciaObservacion);

	AnuenciaObservacionPaqueteDto mapAnuenciaObservacionPaquete(AnuenciaObservacionPaquete anuenciaObservacionPaquete);

	AnuenciaObservacionPaquete populateAnuenciaObservacionPaquete(AnuenciaObservacionPaqueteDto observacionPaquete,
			Anuencia anuencia, User registra, User envia, User solventa, User aprueba, EstatusObservacion estatus);

}
