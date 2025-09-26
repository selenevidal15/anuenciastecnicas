--==========================================ACTIVIDAD TIPO=============================================================
INSERT INTO bpm.actividadtipo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro)
	VALUES (nextval('bpm.actividadtipo_id_seq'), 'TAREA_USUARIO', 'Actividad de tipo Tarea de Usuario', 'Tarea Usuario', 1, now());

INSERT INTO bpm.actividadtipo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro)
	VALUES (nextval('bpm.actividadtipo_id_seq'), 'TAREA_ENVIAR', 'Actividad de tipo Tarea Enviar', 'Tarea Enviar', 1, now());

INSERT INTO bpm.actividadtipo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro)
	VALUES (nextval('bpm.actividadtipo_id_seq'), 'TAREA_RECIBIR', 'Actividad de tipo Tarea Recibir', 'Tarea Recibir', 1, now());

INSERT INTO bpm.actividadtipo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro)
	VALUES (nextval('bpm.actividadtipo_id_seq'), 'TAREA_MANUAL', 'Actividad de tipo Tarea Manual', 'Tarea Manual', 1, now());
--=========================================COMPUERTA TIPO==================================================================

INSERT INTO bpm.compuertatipo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro)
	VALUES (nextval('bpm.compuertatipo_id_seq'), 'EXCLUSIVA', 'Compuerta de tipo exclusiva', 'Exclusiva', 1, now());
	
INSERT INTO bpm.compuertatipo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro)
	VALUES (nextval('bpm.compuertatipo_id_seq'), 'BASADA_EVENTOS', 'Compuerta de tipo basada en eventos', 'Basada en eventos', 1, now());
--=========================================EVENTO TIPO===================================================================

INSERT INTO bpm.eventotipo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro)
	VALUES (nextval('bpm.eventotipo_id_seq'), 'EVENTO_INICIO', 'Evento Inicio', 'Inicio', 1, now());
	
INSERT INTO bpm.eventotipo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro)
	VALUES (nextval('bpm.eventotipo_id_seq'), 'EVENTO_INTERMEDIO', 'Evento Intermedio', 'Intermedio', 1, now());

INSERT INTO bpm.eventotipo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro)
	VALUES (nextval('bpm.eventotipo_id_seq'), 'EVENTO_FIN', 'Evento Fin', 'FIn', 1, now());
--==========================================FLUJO========================================================================

INSERT INTO bpm.flujo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro)
	VALUES (nextval('bpm.flujo_id_seq'), 'FLUJO_ANUENCIA_2019', 'Flujo Anuencia 2019', 'Flujo Anuencia 2019', 1, now());
--==========================================NODO TIPO========================================================================
INSERT INTO bpm.nodotipo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro)
	VALUES (nextval('bpm.nodotipo_id_seq'), 'COMPUERTA', 'Nodo de tipo Compuerta', 'Compuerta', 1, now());

INSERT INTO bpm.nodotipo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro)
	VALUES (nextval('bpm.nodotipo_id_seq'), 'EVENTO', 'Nodo de tipo Evento', 'Evento', 1, now());

INSERT INTO bpm.nodotipo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro)
	VALUES (nextval('bpm.nodotipo_id_seq'), 'ACTIVIDAD', 'Nodo de tipo Actividad', 'Actividad', 1, now());
--==========================================NODOS EVENTO==================================================================
INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'INICIO', 'Inicio del proceso de solicitud de anuencia', 'Inicio', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'EVENTO'));

INSERT INTO bpm.evento(
	id, ideventotipo)
	VALUES ((select id from bpm.nodo where codigo = 'INICIO'), (select id from bpm.eventotipo where codigo = 'EVENTO_INICIO'));

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'ENVIO_VALIDACION', 'Envio de la solicitud a validacion', 'Envio a validacion', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'EVENTO'));

INSERT INTO bpm.evento(
	id, ideventotipo)
	VALUES ((select id from bpm.nodo where codigo = 'ENVIO_VALIDACION'), (select id from bpm.eventotipo where codigo = 'EVENTO_INTERMEDIO'));
	
INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'ENVIO_PREVALIDACION', 'Envio de la solicitud a pre-validación', 'Envio a pre-validación', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'EVENTO'));

INSERT INTO bpm.evento(
	id, ideventotipo)
	VALUES ((select id from bpm.nodo where codigo = 'ENVIO_PREVALIDACION'), (select id from bpm.eventotipo where codigo = 'EVENTO_INTERMEDIO'));

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'VALIDACION_VALIDADOR', 'Validación de la solicitud', 'Validación de la solicitud', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'EVENTO'));

INSERT INTO bpm.evento(
	id, ideventotipo)
	VALUES ((select id from bpm.nodo where codigo = 'VALIDACION_VALIDADOR'), (select id from bpm.eventotipo where codigo = 'EVENTO_INTERMEDIO'));
	
INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'ENVIO_OBSERVACIONES', 'Envio de observaciones de la anuencia', 'Envio de observaciones', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'EVENTO'));

INSERT INTO bpm.evento(
	id, ideventotipo)
	VALUES ((select id from bpm.nodo where codigo = 'ENVIO_OBSERVACIONES'), (select id from bpm.eventotipo where codigo = 'EVENTO_INTERMEDIO'));

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'VALIDACION_AUTORIZA', 'Validación de la anuencia como Autoriza', 'Validación como Autoriza', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'EVENTO'));

INSERT INTO bpm.evento(
	id, ideventotipo)
	VALUES ((select id from bpm.nodo where codigo = 'VALIDACION_AUTORIZA'), (select id from bpm.eventotipo where codigo = 'EVENTO_INTERMEDIO'));

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'APROBACION', 'Aprobación de la validación de la anuencia', 'Aprobación de la validación', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'EVENTO'));

INSERT INTO bpm.evento(
	id, ideventotipo)
	VALUES ((select id from bpm.nodo where codigo = 'APROBACION'), (select id from bpm.eventotipo where codigo = 'EVENTO_INTERMEDIO'));

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'DES_VALIDACION', 'Des-validación de la anuencia', 'Des-validación de la anuencia', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'EVENTO'));

INSERT INTO bpm.evento(
	id, ideventotipo)
	VALUES ((select id from bpm.nodo where codigo = 'DES_VALIDACION'), (select id from bpm.eventotipo where codigo = 'EVENTO_INTERMEDIO'));

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'FINAL', 'Fin del proceso de solicitud de anuencia', 'Final', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'EVENTO'));

INSERT INTO bpm.evento(
	id, ideventotipo)
	VALUES ((select id from bpm.nodo where codigo = 'FINAL'), (select id from bpm.eventotipo where codigo = 'EVENTO_FIN'));
--==========================================NODOS COMPUERTA=====================================================================
INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'ENVIO_SOLICITUD', 'Enviar la solicitud de anuencia', 'Envio solicitud', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'COMPUERTA'));

INSERT INTO bpm.compuerta(
	id, idcompuertatipo)
	VALUES ((select id from bpm.nodo where codigo = 'ENVIO_SOLICITUD'), (select id from bpm.compuertatipo where codigo = 'BASADA_EVENTOS'));

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'VALIDACION', 'Validar si la solicitud cumple con los requerimientos', 'Validación', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'COMPUERTA'));

INSERT INTO bpm.compuerta(
	id, idcompuertatipo)
	VALUES ((select id from bpm.nodo where codigo = 'VALIDACION'), (select id from bpm.compuertatipo where codigo = 'BASADA_EVENTOS'));

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'AUTORIZACION', 'Autorizar la solicitud de anuencia', 'Autorización', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'COMPUERTA'));

INSERT INTO bpm.compuerta(
	id, idcompuertatipo)
	VALUES ((select id from bpm.nodo where codigo = 'AUTORIZACION'), (select id from bpm.compuertatipo where codigo = 'BASADA_EVENTOS'));

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'ES_PREVALIDACION', 'Evaluar si la solicitud está en pre-validacion', 'Es pre-validacion?', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'COMPUERTA'));

INSERT INTO bpm.compuerta(
	id, idcompuertatipo)
	VALUES ((select id from bpm.nodo where codigo = 'ES_PREVALIDACION'), (select id from bpm.compuertatipo where codigo = 'EXCLUSIVA'));

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'ES_PREVALIDADA', 'Evaluar si la solicitud está pre-validada o rechazada', 'Es pre-validada?', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'COMPUERTA'));

INSERT INTO bpm.compuerta(
	id, idcompuertatipo)
	VALUES ((select id from bpm.nodo where codigo = 'ES_PREVALIDADA'), (select id from bpm.compuertatipo where codigo = 'EXCLUSIVA'));

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'ES_AUTORIZADA', 'Evaluar si la solicitud está autorizada o rechazada', 'Es autorizada?', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'COMPUERTA'));

INSERT INTO bpm.compuerta(
	id, idcompuertatipo)
	VALUES ((select id from bpm.nodo where codigo = 'ES_AUTORIZADA'), (select id from bpm.compuertatipo where codigo = 'EXCLUSIVA'));
	
	
--==========================================NODOS ACTIVIDAD=====================================================================
--==========================================ROL DEPENDENCIA=====================================================================
INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'GENERAR_SOLICITUD', 'Generar solicitud de anuencia', 'Generar solicitud', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'GENERAR_SOLICITUD'), 
		(select id from seguridad.accion where codigo = 'GENERAR_SOLICITUD'), (select id from bpm.actividadtipo where codigo = 'TAREA_USUARIO'));	
		
INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'ENVIAR_SOLICITUD_S.A.I.G.', 'Enviar solicitud a la S.A.I.G.', 'Enviar solicitud S.A.I.G.', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'ENVIAR_SOLICITUD_S.A.I.G.'), 
		(select id from seguridad.accion where codigo = 'ENVIAR_SOLICITUD_S.A.I.G.'), (select id from bpm.actividadtipo where codigo = 'TAREA_ENVIAR'));	

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'RECIBIR_SOLICITUD_PRE_VALIDADA', 'Recibir la solicitud pre-validada', 'Recibir solicitud pre-validada', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'RECIBIR_SOLICITUD_PRE_VALIDADA'), 
		(select id from seguridad.accion where codigo = 'RECIBIR_SOLICITUD_PRE_VALIDADA'), (select id from bpm.actividadtipo where codigo = 'TAREA_RECIBIR'));

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'RECIBIR_OBSERVACIONES', 'Recibir observaciones de la solicitud', 'Recibir observaciones', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'RECIBIR_OBSERVACIONES'), 
		(select id from seguridad.accion where codigo = 'RECIBIR_OBSERVACIONES'), (select id from bpm.actividadtipo where codigo = 'TAREA_RECIBIR'));	
		
INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'ENVIAR_CORRECCIONES', 'Enviar correcciones de la solicitud al Validador', 'Enviar correciones', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'ENVIAR_CORRECCIONES'), 
		(select id from seguridad.accion where codigo = 'ENVIAR_CORRECCIONES'), (select id from bpm.actividadtipo where codigo = 'TAREA_ENVIAR'));	
		
INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'RECIBIR_FORMATO_ACEPTACION', 'Recibir formato d aceptacion de la solicitud', 'Recibir formato aceptacion', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'RECIBIR_FORMATO_ACEPTACION'), 
		(select id from seguridad.accion where codigo = 'RECIBIR_FORMATO_ACEPTACION'), (select id from bpm.actividadtipo where codigo = 'TAREA_RECIBIR'));	

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'RECIBIR_FORMATO_RECHAZO', 'Recibir un formato de rechazo de solicitud.', 'Recibir formato rechazo', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'RECIBIR_FORMATO_RECHAZO'), 
		(select id from seguridad.accion where codigo = 'RECIBIR_FORMATO_RECHAZO'), (select id from bpm.actividadtipo where codigo = 'TAREA_RECIBIR'));	


--==========================================ROL  S.A.I.G.=====================================================================
INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'RECIBIR_SOLICITUD_S.A.I.G.', 'Recibir solicitud en S.A.I.G.', 'Recibir solicitud S.A.I.G.', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'RECIBIR_SOLICITUD_S.A.I.G.'), 
		(select id from seguridad.accion where codigo = 'RECIBIR_SOLICITUD_S.A.I.G.'), (select id from bpm.actividadtipo where codigo = 'TAREA_RECIBIR'));	
		
INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'ENVIAR_SOLICITUD_C.M.A.I.G.', 'Enviar solicitud a la C.M.A.I.G.', 'Enviar solicitud C.M.A.I.G.', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'ENVIAR_SOLICITUD_C.M.A.I.G.'), 
		(select id from seguridad.accion where codigo = 'ENVIAR_SOLICITUD_C.M.A.I.G.'), (select id from bpm.actividadtipo where codigo = 'TAREA_ENVIAR'));	


--==========================================ROL  C.M.A.I.G.=====================================================================
INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'RECIBIR_SOLICITUD_C.M.A.I.G.', 'Recibir solicitud en la C.M.A.I.G..', 'Recibir solicitud C.M.A.I.G.', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'RECIBIR_SOLICITUD_C.M.A.I.G.'), 
		(select id from seguridad.accion where codigo = 'RECIBIR_SOLICITUD_C.M.A.I.G.'), (select id from bpm.actividadtipo where codigo = 'TAREA_RECIBIR'));	
	
INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'ENVIAR_SOLICITUD_D.G.E.I.T.I.C.', 'Enviar solicitud al titular de la D.G.E.I.T.I.C.', 'Enviar solicitud D.G.E.I.T.I.C.', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'ENVIAR_SOLICITUD_D.G.E.I.T.I.C.'), 
		(select id from seguridad.accion where codigo = 'ENVIAR_SOLICITUD_D.G.E.I.T.I.C.'), (select id from bpm.actividadtipo where codigo = 'TAREA_ENVIAR'));	

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'RECIBIR_ANUENCIA_FIRMA_C.M.A.I.G.', 'Recibir anuencia para firma como titular de la C.M.A.I.G..', 'Recibir anuencia para firma C.M.A.I.G.', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'RECIBIR_ANUENCIA_FIRMA_C.M.A.I.G.'), 
		(select id from seguridad.accion where codigo = 'RECIBIR_ANUENCIA_FIRMA_C.M.A.I.G.'), (select id from bpm.actividadtipo where codigo = 'TAREA_RECIBIR'));	

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'FIRMAR_ANUENCIA_C.M.A.I.G.', 'Firmar solicitud como titular de la C.M.A.I.G.', 'Firmar solicitud C.M.A.I.G.', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'FIRMAR_ANUENCIA_C.M.A.I.G.'), 
		(select id from seguridad.accion where codigo = 'FIRMAR_ANUENCIA_C.M.A.I.G.'), (select id from bpm.actividadtipo where codigo = 'TAREA_MANUAL'));	
		
INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'ENVIAR_ANUENCIA_FIRMADA_VALIDADOR', 'Enviar solicitud firmada al Validador', 'Enviar solicitud firmada Validador', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'ENVIAR_ANUENCIA_FIRMADA_VALIDADOR'), 
		(select id from seguridad.accion where codigo = 'ENVIAR_ANUENCIA_FIRMADA_VALIDADOR'), (select id from bpm.actividadtipo where codigo = 'TAREA_ENVIAR'));	


--==========================================ROL  D.G.E.I.T.I.C.=====================================================================
INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'RECIBIR_SOLICITUD_D.G.E.I.T.I.C.', 'Recibir solicitud como titular de la D.G.E.I.T.I.C..', 'Recibir solicitud D.G.E.I.T.I.C.', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'RECIBIR_SOLICITUD_D.G.E.I.T.I.C.'), 
		(select id from seguridad.accion where codigo = 'RECIBIR_SOLICITUD_D.G.E.I.T.I.C.'), (select id from bpm.actividadtipo where codigo = 'TAREA_RECIBIR'));	

/*INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'REVISAR_SOLICITUD_D.G.E.I.T.I.C.', 'Revisar solicitud como titular de la D.G.E.I.T.I.C.', 'Revisar solicitud D.G.E.I.T.I.C.', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'REVISAR_SOLICITUD_D.G.E.I.T.I.C.'), 
		(select id from seguridad.accion where codigo = 'REVISAR_SOLICITUD_D.G.E.I.T.I.C.'), (select id from bpm.actividadtipo where codigo = 'TAREA_USUARIO'));*/	
		
INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'ENVIAR_SOLICITUD_VALIDADOR', 'Enviar solicitud al Validador', 'Enviar solicitud Validador', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'ENVIAR_SOLICITUD_VALIDADOR'), 
		(select id from seguridad.accion where codigo = 'ENVIAR_SOLICITUD_VALIDADOR'), (select id from bpm.actividadtipo where codigo = 'TAREA_ENVIAR'));	

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'RECIBIR_ORDEN_IMPRESION_FIRMA_D.G.E.I.T.I.C.', 'Recibir orden de impresion y firma como titular de la D.G.E.I.T.I.C..', 'Recibir orden de impresion y firma D.G.E.I.T.I.C.', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'RECIBIR_ORDEN_IMPRESION_FIRMA_D.G.E.I.T.I.C.'), 
		(select id from seguridad.accion where codigo = 'RECIBIR_ORDEN_IMPRESION_FIRMA_D.G.E.I.T.I.C.'), (select id from bpm.actividadtipo where codigo = 'TAREA_RECIBIR'));	

/*INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'FIRMAR_SOLICITUD_D.G.E.I.T.I.C.', 'Firmar solicitud como titular de la D.G.E.I.T.I.C.', 'Firmar solicitud D.G.E.I.T.I.C.', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'FIRMAR_SOLICITUD_D.G.E.I.T.I.C.'), 
		(select id from seguridad.accion where codigo = 'FIRMAR_SOLICITUD_D.G.E.I.T.I.C.'), (select id from bpm.actividadtipo where codigo = 'TAREA_MANUAL'));*/	
	
INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'IMPRIMIR_FIRMAR_ANUENCIA_D.G.E.I.T.I.C.', 'Imprimir y firmar anuencia como titular de la D.G.E.I.T.I.C.', 'Imprimir  y firmar anuencia como D.G.E.I.T.I.C.', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'IMPRIMIR_FIRMAR_ANUENCIA_D.G.E.I.T.I.C.'), 
		(select id from seguridad.accion where codigo = 'IMPRIMIR_FIRMAR_ANUENCIA_D.G.E.I.T.I.C.'), (select id from bpm.actividadtipo where codigo = 'TAREA_USUARIO'));	

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'ENVIAR_ANUENCIA_FIRMA_C.M.A.I.G.', 'Enviar solicitud para firma C.M.A.I.G.', 'Enviar solicitud para firma C.M.A.I.G.', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'ENVIAR_ANUENCIA_FIRMA_C.M.A.I.G.'), 
		(select id from seguridad.accion where codigo = 'ENVIAR_ANUENCIA_FIRMA_C.M.A.I.G.'), (select id from bpm.actividadtipo where codigo = 'TAREA_ENVIAR'));	



--==========================================ROL  VALIDADOR=====================================================================
INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'RECIBIR_SOLICITUD_VALIDADOR', 'Recibir solicitud como Validador.', 'Recibir solicitud Validador', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'RECIBIR_SOLICITUD_VALIDADOR'), 
		(select id from seguridad.accion where codigo = 'RECIBIR_SOLICITUD_VALIDADOR'), (select id from bpm.actividadtipo where codigo = 'TAREA_RECIBIR'));	

/*INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'REVISAR_SOLICITUD_REVISOR', 'Revisar solicitud como Revisor', 'Revisar solicitud como Revisor', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'REVISAR_SOLICITUD_REVISOR'), 
		(select id from seguridad.accion where codigo = 'REVISAR_SOLICITUD_REVISOR'), (select id from bpm.actividadtipo where codigo = 'TAREA_USUARIO'));*/
		
		
INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'ENVIAR_OBSERVACIONES', 'Enviar observaciones a la dependencia', 'Enviar observaciones', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'ENVIAR_OBSERVACIONES'), 
		(select id from seguridad.accion where codigo = 'ENVIAR_OBSERVACIONES'), (select id from bpm.actividadtipo where codigo = 'TAREA_ENVIAR'));	

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'RECIBIR_OBSERVACIONES_SOLVENTADAS', 'Recibir observaciones solventadas', 'Recibir solventadas', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'RECIBIR_OBSERVACIONES_SOLVENTADAS'), 
		(select id from seguridad.accion where codigo = 'RECIBIR_OBSERVACIONES_SOLVENTADAS'), (select id from bpm.actividadtipo where codigo = 'TAREA_RECIBIR'));	

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'VALIDAR_SOLICITUD', 'Validar la solicitud', 'Validar solicitud', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'VALIDAR_SOLICITUD'), 
		(select id from seguridad.accion where codigo = 'VALIDAR_SOLICITUD'), (select id from bpm.actividadtipo where codigo = 'TAREA_USUARIO'));	

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'PRE_VALIDAR_SOLICITUD', 'Pre-validar la solicitud', 'Pre-validar solicitud', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'PRE_VALIDAR_SOLICITUD'), 
		(select id from seguridad.accion where codigo = 'PRE_VALIDAR_SOLICITUD'), (select id from bpm.actividadtipo where codigo = 'TAREA_USUARIO'));

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'RE_VALIDAR_SOLICITUD', 'Re-validar la solicitud', 'Re-validar solicitud', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'RE_VALIDAR_SOLICITUD'), 
		(select id from seguridad.accion where codigo = 'RE_VALIDAR_SOLICITUD'), (select id from bpm.actividadtipo where codigo = 'TAREA_USUARIO'));	

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'ENVIAR_SOLICITUD_PRE_VALIDADA', 'Enviar solicitud pre-validada a la Dependencia', 'Enviar solicitud pre-validada a la Dependencia', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'ENVIAR_SOLICITUD_PRE_VALIDADA'), 
		(select id from seguridad.accion where codigo = 'ENVIAR_SOLICITUD_PRE_VALIDADA'), (select id from bpm.actividadtipo where codigo = 'TAREA_ENVIAR'));	
--==========================================ROL  AUTORIZA=====================================================================
INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'REVISAR_VALIDACION', 'Revisar Validación de la solicitud de anuencia', 'Revisar validación', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'REVISAR_VALIDACION'), 
		(select id from seguridad.accion where codigo = 'REVISAR_VALIDACION'), (select id from bpm.actividadtipo where codigo = 'TAREA_USUARIO'));	

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'APROBAR_VALIDACION', 'Aprobar la validación de la solicitud de anuencia', 'Aprobar la validación', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'APROBAR_VALIDACION'), 
		(select id from seguridad.accion where codigo = 'APROBAR_VALIDACION'), (select id from bpm.actividadtipo where codigo = 'TAREA_USUARIO'));	

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'DES_VALIDAR', 'Des-validar la solicitud de anuencia', 'Des-validar la solicitud', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'DES_VALIDAR'), 
		(select id from seguridad.accion where codigo = 'DES_VALIDAR'), (select id from bpm.actividadtipo where codigo = 'TAREA_USUARIO'));	
			
INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'ENVIAR_FORMATO_RECHAZO', 'Enviar formato de rechazo a la dependencia', 'Enviar formato rechazo', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'ENVIAR_FORMATO_RECHAZO'), 
		(select id from seguridad.accion where codigo = 'ENVIAR_FORMATO_RECHAZO'), (select id from bpm.actividadtipo where codigo = 'TAREA_ENVIAR'));	
	
INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'ENVIAR_ORDEN_IMPRESION_FIRMA_D.G.E.I.T.I.C.', 'Enviar orden de impresion y firma al titular de la D.G.E.I.T.I.C.', 'Enviar orden impresion y firma D.G.E.I.T.I.C.', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'ENVIAR_ORDEN_IMPRESION_FIRMA_D.G.E.I.T.I.C.'), 
		(select id from seguridad.accion where codigo = 'ENVIAR_ORDEN_IMPRESION_FIRMA_D.G.E.I.T.I.C.'), (select id from bpm.actividadtipo where codigo = 'TAREA_ENVIAR'));	

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'RECIBIR_ANUENCIA_FIRMADA', 'Recibir anuencia firmada', 'Recibir anuencia firmada', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'RECIBIR_ANUENCIA_FIRMADA'), 
		(select id from seguridad.accion where codigo = 'RECIBIR_ANUENCIA_FIRMADA'), (select id from bpm.actividadtipo where codigo = 'TAREA_RECIBIR'));	

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'ENVIAR_FORMATO_ACEPTACION', 'Enviar formato de aceptacion a la dependencia', 'Enviar formato aceptacion', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'ENVIAR_FORMATO_ACEPTACION'), 
		(select id from seguridad.accion where codigo = 'ENVIAR_FORMATO_ACEPTACION'), (select id from bpm.actividadtipo where codigo = 'TAREA_ENVIAR'));	
	
--==========================================SECUENCIAS=====================================================================
INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Inicio del proceso', 
		(select id from bpm.nodo where codigo = 'INICIO'), 
		(select id from bpm.nodo where codigo = 'GENERAR_SOLICITUD'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Envio de la solicitud', 
		(select id from bpm.nodo where codigo = 'GENERAR_SOLICITUD'), 
		(select id from bpm.nodo where codigo = 'ENVIO_SOLICITUD'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Envio a validacion', 
		(select id from bpm.nodo where codigo = 'ENVIO_SOLICITUD'), 
		(select id from bpm.nodo where codigo = 'ENVIO_VALIDACION'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Envio a pre-validación', 
		(select id from bpm.nodo where codigo = 'ENVIO_SOLICITUD'), 
		(select id from bpm.nodo where codigo = 'ENVIO_PREVALIDACION'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Envío a la S.A.I.G.', 
		(select id from bpm.nodo where codigo = 'ENVIO_VALIDACION'), 
		(select id from bpm.nodo where codigo = 'ENVIAR_SOLICITUD_S.A.I.G.'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Enviar a pre-validación', 
		(select id from bpm.nodo where codigo = 'ENVIO_PREVALIDACION'), 
		(select id from bpm.nodo where codigo = 'ENVIAR_SOLICITUD_VALIDADOR'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Recepción en S.A.I.G.', 
		(select id from bpm.nodo where codigo = 'ENVIAR_SOLICITUD_S.A.I.G.'), 
		(select id from bpm.nodo where codigo = 'RECIBIR_SOLICITUD_S.A.I.G.'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Envío a C.M.A.I.G.', 
		(select id from bpm.nodo where codigo = 'RECIBIR_SOLICITUD_S.A.I.G.'), 
		(select id from bpm.nodo where codigo = 'ENVIAR_SOLICITUD_C.M.A.I.G.'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Recepción en C.M.A.I.G.', 
		(select id from bpm.nodo where codigo = 'ENVIAR_SOLICITUD_C.M.A.I.G.'), 
		(select id from bpm.nodo where codigo = 'RECIBIR_SOLICITUD_C.M.A.I.G.'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Envío a D.G.E.I.T.I.C.', 
		(select id from bpm.nodo where codigo = 'RECIBIR_SOLICITUD_C.M.A.I.G.'), 
		(select id from bpm.nodo where codigo = 'ENVIAR_SOLICITUD_D.G.E.I.T.I.C.'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Recepción en D.G.E.I.T.I.C.', 
		(select id from bpm.nodo where codigo = 'ENVIAR_SOLICITUD_D.G.E.I.T.I.C.'), 
		(select id from bpm.nodo where codigo = 'RECIBIR_SOLICITUD_D.G.E.I.T.I.C.'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Envío al Validador', 
		(select id from bpm.nodo where codigo = 'RECIBIR_SOLICITUD_D.G.E.I.T.I.C.'), 
		(select id from bpm.nodo where codigo = 'ENVIAR_SOLICITUD_VALIDADOR'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Recepción en Validador', 
		(select id from bpm.nodo where codigo = 'ENVIAR_SOLICITUD_VALIDADOR'), 
		(select id from bpm.nodo where codigo = 'RECIBIR_SOLICITUD_VALIDADOR'));
		
--Fin secuencias de los nodos genericos========================================================================================
--Secuencias de la dependencia========================================================		
		
INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Se solventan las observaciones', 
		(select id from bpm.nodo where codigo = 'RECIBIR_OBSERVACIONES'), 
		(select id from bpm.nodo where codigo = 'ENVIAR_CORRECCIONES'));
		
INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'El proceso termina con solicitud rechazada', 
		(select id from bpm.nodo where codigo = 'RECIBIR_FORMATO_RECHAZO'), 
		(select id from bpm.nodo where codigo = 'FINAL'));
				
INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'El proceso termina con solicitud aprobada', 
		(select id from bpm.nodo where codigo = 'RECIBIR_FORMATO_ACEPTACION'), 
		(select id from bpm.nodo where codigo = 'FINAL'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Se envia la solicitud pre-validada a revision', 
		(select id from bpm.nodo where codigo = 'RECIBIR_SOLICITUD_PRE_VALIDADA'), 
		(select id from bpm.nodo where codigo = 'ENVIAR_SOLICITUD_S.A.I.G.'));

--Secuencias de C.M.A.I.G.============================================================
INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Recepción de anuencia para firma', 
		(select id from bpm.nodo where codigo = 'ENVIAR_ANUENCIA_FIRMA_C.M.A.I.G.'), 
		(select id from bpm.nodo where codigo = 'RECIBIR_ANUENCIA_FIRMA_C.M.A.I.G.'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Firma de la anuencia en C.M.A.I.G.', 
		(select id from bpm.nodo where codigo = 'RECIBIR_ANUENCIA_FIRMA_C.M.A.I.G.'), 
		(select id from bpm.nodo where codigo = 'FIRMAR_ANUENCIA_C.M.A.I.G.'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Envio de la anuencia firmada al Validador', 
		(select id from bpm.nodo where codigo = 'FIRMAR_ANUENCIA_C.M.A.I.G.'), 
		(select id from bpm.nodo where codigo = 'ENVIAR_ANUENCIA_FIRMADA_VALIDADOR'));
		
INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Recepción de la anuencia firmada', 
		(select id from bpm.nodo where codigo = 'ENVIAR_ANUENCIA_FIRMADA_VALIDADOR'), 
		(select id from bpm.nodo where codigo = 'RECIBIR_ANUENCIA_FIRMADA'));
--Seceuncias D.G.E.I.T.I.C.===========================================================
INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Recepción de orden de impresión y firma de la anuencia', 
		(select id from bpm.nodo where codigo = 'ENVIAR_ORDEN_IMPRESION_FIRMA_D.G.E.I.T.I.C.'), 
		(select id from bpm.nodo where codigo = 'RECIBIR_ORDEN_IMPRESION_FIRMA_D.G.E.I.T.I.C.'));
		
INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Impresión y firma de la anuencia', 
		(select id from bpm.nodo where codigo = 'RECIBIR_ORDEN_IMPRESION_FIRMA_D.G.E.I.T.I.C.'), 
		(select id from bpm.nodo where codigo = 'IMPRIMIR_FIRMAR_ANUENCIA_D.G.E.I.T.I.C.'));
		
INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Envío de anuencia para firma a C.M.A.I.G.', 
		(select id from bpm.nodo where codigo = 'IMPRIMIR_FIRMAR_ANUENCIA_D.G.E.I.T.I.C.'), 
		(select id from bpm.nodo where codigo = 'ENVIAR_ANUENCIA_FIRMA_C.M.A.I.G.'));		

--Secuencias del validador=========================================================================		
INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Validación de la anuencia', 
		(select id from bpm.nodo where codigo = 'RECIBIR_SOLICITUD_VALIDADOR'), 
		(select id from bpm.nodo where codigo = 'VALIDACION'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Validar captura y envío de observaciones', 
		(select id from bpm.nodo where codigo = 'VALIDACION'), 
		(select id from bpm.nodo where codigo = 'ENVIO_OBSERVACIONES'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Sucede el envío de observaciones', 
		(select id from bpm.nodo where codigo = 'ENVIO_OBSERVACIONES'), 
		(select id from bpm.nodo where codigo = 'ENVIAR_OBSERVACIONES'));
		
INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Se notifica el envío de observaciones', 
		(select id from bpm.nodo where codigo = 'ENVIAR_OBSERVACIONES'), 
		(select id from bpm.nodo where codigo = 'RECIBIR_OBSERVACIONES'));
		
INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Validar si la solicitud es validada', 
		(select id from bpm.nodo where codigo = 'VALIDACION'), 
		(select id from bpm.nodo where codigo = 'VALIDACION_VALIDADOR'));
		
INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Sucede la validación de la solicitud', 
		(select id from bpm.nodo where codigo = 'VALIDACION_VALIDADOR'), 
		(select id from bpm.nodo where codigo = 'ES_PREVALIDACION'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'enProcesoValidacion', 
		(select id from bpm.nodo where codigo = 'ES_PREVALIDACION'), 
		(select id from bpm.nodo where codigo = 'VALIDAR_SOLICITUD'));	

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'enProcesoPreValidacion', 
		(select id from bpm.nodo where codigo = 'ES_PREVALIDACION'), 
		(select id from bpm.nodo where codigo = 'PRE_VALIDAR_SOLICITUD'));	

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Se pre-valida la solicitud', 
		(select id from bpm.nodo where codigo = 'PRE_VALIDAR_SOLICITUD'), 
		(select id from bpm.nodo where codigo = 'ES_PREVALIDADA'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Pre-validada', 
		(select id from bpm.nodo where codigo = 'ES_PREVALIDADA'), 
		(select id from bpm.nodo where codigo = 'ENVIAR_SOLICITUD_PRE_VALIDADA'));	

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Pre-rechazada', 
		(select id from bpm.nodo where codigo = 'ES_PREVALIDADA'), 
		(select id from bpm.nodo where codigo = 'ENVIAR_FORMATO_RECHAZO'));					

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Se envia la solicitud pre-validada', 
		(select id from bpm.nodo where codigo = 'ENVIAR_SOLICITUD_PRE_VALIDADA'), 
		(select id from bpm.nodo where codigo = 'RECIBIR_SOLICITUD_PRE_VALIDADA'));	

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Revisión de observaciones solventadas', 
		(select id from bpm.nodo where codigo = 'ENVIAR_CORRECCIONES'), 
		(select id from bpm.nodo where codigo = 'RECIBIR_OBSERVACIONES_SOLVENTADAS'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Validación de la anuencia solventada', 
		(select id from bpm.nodo where codigo = 'RECIBIR_OBSERVACIONES_SOLVENTADAS'), 
		(select id from bpm.nodo where codigo = 'VALIDACION'));
		
INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Se notifica la validación al rol Autoriza', 
		(select id from bpm.nodo where codigo = 'VALIDAR_SOLICITUD'), 
		(select id from bpm.nodo where codigo = 'REVISAR_VALIDACION'));	

		
--Secuencias Autoriza============================================================================
INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Se procede a autorizar la anuencia', 
		(select id from bpm.nodo where codigo = 'REVISAR_VALIDACION'), 
		(select id from bpm.nodo where codigo = 'AUTORIZACION'));
		
INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Sucede la re-validacion de la solicitud', 
		(select id from bpm.nodo where codigo = 'AUTORIZACION'), 
		(select id from bpm.nodo where codigo = 'VALIDACION_AUTORIZA'));		
		
INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Se realiza la re-validacion de la solicitud', 
		(select id from bpm.nodo where codigo = 'VALIDACION_AUTORIZA'), 
		(select id from bpm.nodo where codigo = 'RE_VALIDAR_SOLICITUD'));	
				
INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Termina la re-validación de la solicitud', 
		(select id from bpm.nodo where codigo = 'RE_VALIDAR_SOLICITUD'), 
		(select id from bpm.nodo where codigo = 'AUTORIZACION'));	
		
INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Sucede la aprobacion de la validación de la solicitud', 
		(select id from bpm.nodo where codigo = 'AUTORIZACION'), 
		(select id from bpm.nodo where codigo = 'APROBACION'));		
		
INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Se realiza la aprobacion de la validación', 
		(select id from bpm.nodo where codigo = 'APROBACION'), 
		(select id from bpm.nodo where codigo = 'APROBAR_VALIDACION'));	
		
INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Se evalua el estatus de la anuencia', 
		(select id from bpm.nodo where codigo = 'APROBAR_VALIDACION'), 
		(select id from bpm.nodo where codigo = 'ES_AUTORIZADA'));
			
INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Rechazada', 
		(select id from bpm.nodo where codigo = 'ES_AUTORIZADA'), 
		(select id from bpm.nodo where codigo = 'ENVIAR_FORMATO_RECHAZO'));		
		
INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Aprobada', 
		(select id from bpm.nodo where codigo = 'ES_AUTORIZADA'),
		(select id from bpm.nodo where codigo = 'ENVIAR_ORDEN_IMPRESION_FIRMA_D.G.E.I.T.I.C.'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Recepción de anuencia firmada', 
		(select id from bpm.nodo where codigo = 'RECIBIR_ANUENCIA_FIRMADA'), 
		(select id from bpm.nodo where codigo = 'ENVIAR_FORMATO_ACEPTACION'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Envio de formato de aceptacion', 
		(select id from bpm.nodo where codigo = 'ENVIAR_FORMATO_ACEPTACION'), 
		(select id from bpm.nodo where codigo = 'RECIBIR_FORMATO_ACEPTACION'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Envio de formato de rechazo', 
		(select id from bpm.nodo where codigo = 'ENVIAR_FORMATO_RECHAZO'), 
		(select id from bpm.nodo where codigo = 'RECIBIR_FORMATO_RECHAZO'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Sucede la des-validacion de la solicitud', 
		(select id from bpm.nodo where codigo = 'AUTORIZACION'), 
		(select id from bpm.nodo where codigo = 'DES_VALIDACION'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Se realiza la actividad de des-validar la solicitud', 
		(select id from bpm.nodo where codigo = 'DES_VALIDACION'), 
		(select id from bpm.nodo where codigo = 'DES_VALIDAR'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Recibir la solicitud posterior a la des-validacion', 
		(select id from bpm.nodo where codigo = 'DES_VALIDAR'), 
		(select id from bpm.nodo where codigo = 'RECIBIR_SOLICITUD_VALIDADOR'));
--==========================================COMPUERTA EXCLUSIVA=============================================================

INSERT INTO bpm.compuertaexclusiva(
	id, idsecuenciaverdadero, idsecuenciafalso, codigoestado)
	VALUES ((select id from bpm.nodo where codigo = 'ES_AUTORIZADA'), 
			(select id from bpm.secuencia where nombre = 'Aprobada'), 
			(select id from bpm.secuencia where nombre = 'Rechazada'),
			'APROBADA');

INSERT INTO bpm.compuertaexclusiva(
	id, idsecuenciaverdadero, idsecuenciafalso, codigoestado)
	VALUES ((select id from bpm.nodo where codigo = 'ES_PREVALIDADA'), 
			(select id from bpm.secuencia where nombre = 'Pre-validada'), 
			(select id from bpm.secuencia where nombre = 'Pre-rechazada'),
			'PRE_VALIDADA');

INSERT INTO bpm.compuertaexclusiva(
	id, idsecuenciaverdadero, idsecuenciafalso, codigoestado)
	VALUES ((select id from bpm.nodo where codigo = 'ES_PREVALIDACION'), 
			(select id from bpm.secuencia where nombre = 'enProcesoPreValidacion'), 
			(select id from bpm.secuencia where nombre = 'enProcesoValidacion'),
			'EN_PREVALIDACION');		
--==========================================PROCESO PILOTO=============================================================
INSERT INTO bpm.proceso(
	id, idusuario, idflujo, fecharegistro)
	VALUES (1, 
			(select id from seguridad.usuario where usuario = 'sistema'),
			(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'),
			now());
			
--==========================================update para acortar el camino de la validacion==============================			
update bpm.secuencia set idnododestino = 30 where idnododestino = 16;