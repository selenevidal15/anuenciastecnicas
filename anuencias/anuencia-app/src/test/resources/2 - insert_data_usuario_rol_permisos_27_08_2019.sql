--insert usuarios ,roles, permisos ,acciones

--INSERT ACCION
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) VALUES (nextval('seguridad.accion_id_seq'), 'ACCESAR', 'Permite unicamente el acceso al modulo', 'Permite unicamente el acceso al modulo', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) VALUES (nextval('seguridad.accion_id_seq'), 'EDITAR', 'Permite la accion de editar en el modulo.', 'Permite la accion de editar en el modulo.', 1, now());

INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
VALUES (nextval('seguridad.accion_id_seq'), 'VER_OTRAS_ENTIDADES', 'Permite ver otras entidades.', 'Permite ver otras entidades.', 1, now());

--ACCIONES DEL FLUJO
--ACCIONES PARA EL ROL DE SOLICITANTE
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'GENERAR_SOLICITUD', 'Permite generar una solicitud de anuencia.', 
		'Permite generar una solicitud de anuencia.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'ENVIAR_SOLICITUD_S.A.I.G.', 'Permite enviar una solicitud al titular de la S.A.I.G.', 
		'Permite enviar una solicitud al titular de la SA.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'RECIBIR_OBSERVACIONES', 'Permite recibir observaciones de la solicitud.', 
		'Permite recibir observaciones de la solicitud.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'SOLVENTAR_OBSERVACION', 'Permite solventar observaciones de la solicitud.', 
		'Permite solventar observaciones de la solicitud.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'ENVIAR_CORRECCIONES', 'Permite enviar correcciones de la solicitud al Revisor.', 
		'Permite enviar correcciones de la solicitud al Revisor.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'RECIBIR_FORMATO_RECHAZO', 'Permite recibir un formato de rechazo de solicitud.', 
		'Permite recibir un formato de rechazo de solicitud.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'RECIBIR_FORMATO_ACEPTACION', 'Permite recibir un formato de aceptacion de solicitud', 
		'Permite recibir un formato de aceptacion de solicitud.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'RECIBIR_SOLICITUD_PRE_VALIDADA', 'Permite recibir una solicitud pre-validada', 
		'Permite recibir un formato de aceptacion de solicitud.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'VISUALIZAR_IFORMACION', 'Permite vizualizar informacion', 
		'Permite vizualizar informacion.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'VISUALIZAR_LISTA_MENU', 'Permite vizualizar todas las opciones del menú en la bandeja', 
		'Permite vizualizar todas las opciones del menú en la bandeja.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'VISUALIZAR_MENU_RESTRINGIDO', 'Permite vizualizar las opciones perzonalizadas del menú en la bandeja', 
		'Permite vizualizar las opciones perzonalizadas del menú en la bandeja.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'CANCELAR_ANUENCIA', 'Permite cancelar la anuencia.', 
		'Permite cancelar la anuencia.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'MENU_RECEPCION', 'Permite vizualizar las opciones perzonalizadas del menú en la recepcioón.', 
		'Permite vizualizar las opciones perzonalizadas del menú en la recepcioón.', 1, now());

INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'EDITAR_PERFIL', 'Permite editar el perfil del usuario.', 
		'Permite editar el perfil del usuario.', 1, now());

INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'EDITAR_USUARIO', 'Permite editar los datos del usuario', 
		'Permite editar los datos del usuario', 1, now());
		
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'MODIFICAR_PREVALIDADA', 'Permite editar fecha en pre-validación.', 
		'Permite editar fecha en pre-validación.', 1, now()); 
		
--ACCIONES PARA EL ROL DE SA
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'RECIBIR_SOLICITUD_S.A.I.G.', 'Permite recibir una solicitud como titular de la S.A.I.G.', 
		'Permite recibir una solicitud como titular de la SA.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'ENVIAR_SOLICITUD_C.M.A.I.G.', 'Permite enviar una solicitud al titular de la C.M.A.I.G..', 
		'Permite enviar una solicitud al titular de la C.M.A.I.G..', 1, now());
		
--ACCIONES PARA EL ROL DE C.M.A.I.G.
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'RECIBIR_SOLICITUD_C.M.A.I.G.', 'Permite recibir una solicitud como titular de la C.M.A.I.G..', 
		'Permite recibir una solicitud como titular de la C.M.A.I.G..', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'ENVIAR_SOLICITUD_D.G.E.I.T.I.C.', 'Permite enviar una solicitud al titular de la D.G.E.I.T.I.C..', 
		'Permite enviar una solicitud al titular de la D.G.E.I.T.I.C..', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'RECIBIR_ANUENCIA_FIRMA_C.M.A.I.G.', 'Permite recibir una anuencia para firma como titular de la C.M.A.I.G..', 
		'Permite recibir una anuencia para firma como titular de la C.M.A.I.G..', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'FIRMAR_ANUENCIA_C.M.A.I.G.', 'Permite firmar una anuencia como titular de la C.M.A.I.G..', 
		'Permite firmar una anuencia como titular de la C.M.A.I.G..', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'ENVIAR_ANUENCIA_FIRMADA_VALIDADOR', 'Permite enviar una anuencia firmada al Validador.', 
		'Permite enviar una anuencia firmada al Validador.', 1, now());

--ACCIONES PARA EL ROL DE D.G.E.I.T.I.C.
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'RECIBIR_SOLICITUD_D.G.E.I.T.I.C.', 'Permite recibir una solicitud como titular de la D.G.E.I.T.I.C..', 
		'Permite recibir una solicitud como titular de la D.G.E.I.T.I.C..', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'ENVIAR_SOLICITUD_VALIDADOR', 'Permite enviar una solicitud al Validador.', 
		'Permite enviar una solicitud al Revisor.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'RECIBIR_ORDEN_IMPRESION_FIRMA_D.G.E.I.T.I.C.', 'Permite recibir una orden de impresion y firma de anuencia como titular de la D.G.E.I.T.I.C..', 
		'Permite recibir una orden de impresion y firma de anuencia como titular de la D.G.E.I.T.I.C..', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'IMPRIMIR_FIRMAR_ANUENCIA_D.G.E.I.T.I.C.', 'Permite imprimir y firmar una anuencia.', 
		'Permite imprimir y firmar una anuencia.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'ENVIAR_ANUENCIA_FIRMA_C.M.A.I.G.', 'Permite enviar una anuencia para firma al titular de la C.M.A.I.G..', 
		'Permite enviar una anuencia para firma al titular de la C.M.A.I.G..', 1, now());

--ACCIONES PARA EL ROL DE VALIDADOR		
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'RECIBIR_SOLICITUD_VALIDADOR', 'Permite recibir una solicitud como Validador.', 
		'Permite recibir una solicitud como Revisor.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'GENERAR_OBSERVACIONES', 'Permite generar observaciones a la Solicitud de Anuencia.', 
		'Permite generar observaciones a la Solicitud de Anuencia.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'ENVIAR_OBSERVACIONES', 'Permite enviar observaciones a la Dependencia.', 
		'Permite enviar observaciones a la Dependencia.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'RECIBIR_OBSERVACIONES_SOLVENTADAS', 'Permite recibir observaciones solventadas.', 
		'Permite recibir observaciones solventadas.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'VALIDAR_SOLICITUD', 'Permite validar una solicitud de anuencia.', 
		'Permite validar una solicitud de anuencia.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'PRE_VALIDAR_SOLICITUD', 'Permite pre-validar una solicitud de anuencia.', 
		'Permite pre-validar una solicitud de anuencia.', 1, now());	
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'ENVIAR_SOLICITUD_PRE_VALIDADA', 'Permite enviar una solicitud pre-validada', 
		'Permite recibir un formato de aceptacion de solicitud.', 1, now());		

--ACCIONES PARA EL ROL DE AUTORIZA
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'REVISAR_VALIDACION', 'Permite revisar la validación de una solicitud de anuencia.', 
		'Permite revisar la validación de una solicitud de anuencia.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'ENVIAR_FORMATO_RECHAZO', 'Permite enviar un formato de rechazo.', 
		'Permite enviar un formato de rechazo.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'ENVIAR_ORDEN_IMPRESION_FIRMA_D.G.E.I.T.I.C.', 'Permite enviar una orden de impresion al titular de la D.G.E.I.T.I.C..', 
		'Permite enviar una orden de impresion al titular de la D.G.E.I.T.I.C..', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'RECIBIR_ANUENCIA_FIRMADA', 'Permite recibir una anuencia firmada.', 
		'Permite recibir una anuencia firmada.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'ENVIAR_FORMATO_ACEPTACION', 'Permite enviar un formato de aceptacion.', 
		'Permite enviar un formato de aceptacion.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'APROBAR_VALIDACION', 'Permite aprobar la validación de una solicitud de anuencia.', 
		'Permite aprobar la validación de una solicitud de anuencia.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'RE_VALIDAR_SOLICITUD', 'Permite re-validar una solicitud de anuencia.', 
		'Permite re-validar una solicitud de anuencia.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'EDITAR_DATOS_GENERALES', 'Editar datos generales.', 
		'Editar Datos Generales.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'DES_VALIDAR', 'Permite desvalidar la solicitud de anuencia.', 
		'Permite desvalidar la solicitud de anuencia.', 1, now());

--INSERT MODULO AGRUPACION
INSERT INTO seguridad.modulo_agrupacion (id, codigo, descripcion, formatosalida, activo, fecharegistro, orden) 
	VALUES (nextval('seguridad.moduloagrupacion_id_seq'), 'ANUENCIA', 'Agrupacion de modulos de administración de sistemas', 'Anuencia', 1, now(), 100);
INSERT INTO seguridad.modulo_agrupacion (id, codigo, descripcion, formatosalida, activo, fecharegistro, orden) 
	VALUES (nextval('seguridad.moduloagrupacion_id_seq'), 'CATALOGO', 'Agrupacion de modulos que son catálgos del sistemas', 'Catálogos de sistema', 1, now(), 200);
INSERT INTO seguridad.modulo_agrupacion (id, codigo, descripcion, formatosalida, activo, fecharegistro, orden) 
	VALUES (nextval('seguridad.moduloagrupacion_id_seq'), 'REPORTES', 'Agrupacion de modulos que son Reportes', 'Reportes', 1, now(), 300);
INSERT INTO seguridad.modulo_agrupacion (id, codigo, descripcion, formatosalida, activo, fecharegistro, orden) 
	VALUES (nextval('seguridad.moduloagrupacion_id_seq'), 'PLANTILLA', 'Agrupacion de modulos de plantillas', 'Plantillas', 1, now(), 400);

	
--INSERT MODULO
INSERT INTO seguridad.modulo (id, codigo, descripcion, formatosalida, activo, fecharegistro, idmoduloagrupacion, url, logo, orden) 
	VALUES (nextval('seguridad.modulo_id_seq'), 'CAPTURA', 'Registre nuevas anuencias', 'Registro de Anuencias', 1, now(), (select id from seguridad.modulo_agrupacion where codigo = 'ANUENCIA'), 'anuencia', 'fa-file-text-o', 110);
INSERT INTO seguridad.modulo (id, codigo, descripcion, formatosalida, activo, fecharegistro, idmoduloagrupacion, url, logo, orden) 
	VALUES (nextval('seguridad.modulo_id_seq'), 'BANDEJA', 'Bandeja de anuencias', 'Bandeja', 1, now(), (select id from seguridad.modulo_agrupacion where codigo = 'ANUENCIA'), 'bandeja', 'fa-list-alt', 120);
INSERT INTO seguridad.modulo (id, codigo, descripcion, formatosalida, activo, fecharegistro, idmoduloagrupacion, url, logo, orden) 
	VALUES (nextval('seguridad.modulo_id_seq'), 'USUARIO', 'Registro de usuario', 'Registro de Usuario', 1, now(), (select id from seguridad.modulo_agrupacion where codigo = 'CATALOGO'), 'usuario', 'fa-user-circle', 210);
INSERT INTO seguridad.modulo (id, codigo, descripcion, formatosalida, activo, fecharegistro, idmoduloagrupacion, url, logo, orden) 
	VALUES (nextval('seguridad.modulo_id_seq'), 'PROYECTOS', 'proyectos del sistema', 'Proyectos', 1, now(), (select id from seguridad.modulo_agrupacion where codigo = 'CATALOGO'), 'proyecto', 'fa-shopping-cart', 220);
INSERT INTO seguridad.modulo (id, codigo, descripcion, formatosalida, activo, fecharegistro, idmoduloagrupacion, url, logo, orden) 
	VALUES (nextval('seguridad.modulo_id_seq'), 'LISTADOPROYECTO', 'Listado del proyecto', 'Listado de proyectos', 1, now(), (select id from seguridad.modulo_agrupacion where codigo = 'CATALOGO'), 'listadoproyecto', 'fa-shopping-cart', 230);
INSERT INTO seguridad.modulo (id, codigo, descripcion, formatosalida, activo, fecharegistro, idmoduloagrupacion, url, logo, orden) 
	VALUES (nextval('seguridad.modulo_id_seq'), 'PARTIDAS', 'Partidas', 'Partidas', 1, now(), (select id from seguridad.modulo_agrupacion where codigo = 'CATALOGO'), 'partida', 'fa-shopping-cart', 240);
INSERT INTO seguridad.modulo (id, codigo, descripcion, formatosalida, activo, fecharegistro, idmoduloagrupacion, url, logo, orden) 
	VALUES (nextval('seguridad.modulo_id_seq'), 'LISTADOPARTIDAS', 'Listado de Partidas', 'Listado de Partidas', 1, now(), (select id from seguridad.modulo_agrupacion where codigo = 'CATALOGO'), 'listadopartida', 'fa-shopping-cart', 250);
INSERT INTO seguridad.modulo (id, codigo, descripcion, formatosalida, activo, fecharegistro, idmoduloagrupacion, url, logo, orden) 
	VALUES (nextval('seguridad.modulo_id_seq'), 'REPORTESESPECIALES', 'Reportes especiales', 'Reportes Especiales', 1, now(), (select id from seguridad.modulo_agrupacion where codigo = 'REPORTES'), 'reporteespecial', 'fa-shopping-cart', 310);
INSERT INTO seguridad.modulo (id, codigo, descripcion, formatosalida, activo, fecharegistro, idmoduloagrupacion, url, logo, orden) 
	VALUES (nextval('seguridad.modulo_id_seq'), 'REPORTEDEPENDENCIA', 'Reportes dependencias', 'Reportes Dependencias', 1, now(), (select id from seguridad.modulo_agrupacion where codigo = 'REPORTES'), 'reportedependencia', 'fa-shopping-cart', 320);
INSERT INTO seguridad.modulo (id, codigo, descripcion, formatosalida, activo, fecharegistro, idmoduloagrupacion, url, logo, orden) 
	VALUES (nextval('seguridad.modulo_id_seq'), 'PLANTILLAOFICIO', 'Plantilla de oficios', 'Plantilla Oficios', 1, now(), (select id from seguridad.modulo_agrupacion where codigo = 'PLANTILLA'), 'plantillaOficio', 'fa-file-pdf-o', 321);
INSERT INTO seguridad.modulo (id, codigo, descripcion, formatosalida, activo, fecharegistro, idmoduloagrupacion, url, logo, orden) 
	VALUES (nextval('seguridad.modulo_id_seq'), 'PLANTILLADICTAMENVISTOBUENO', 'Plantilla de Dictamen y Visto Bueno', 'Plantilla Dictamen-Visto Bueno', 1, now(), (select id from seguridad.modulo_agrupacion where codigo = 'PLANTILLA'), 'plantillaDictamenVb', 'fa-file-pdf-o', 322);
INSERT INTO seguridad.modulo (id, codigo, descripcion, formatosalida, activo, fecharegistro, idmoduloagrupacion, url, logo, orden) 
	VALUES (nextval('seguridad.modulo_id_seq'), 'PLANTILLASOLICITUD', 'Plantilla de Solicitud', 'Plantilla Solicitud', 1, now(), (select id from seguridad.modulo_agrupacion where codigo = 'PLANTILLA'), 'plantillaSolicitud', 'fa-file-pdf-o', 323);
INSERT INTO seguridad.modulo (id, codigo, descripcion, formatosalida, activo, fecharegistro, idmoduloagrupacion, url, logo, orden) 
	VALUES (nextval('seguridad.modulo_id_seq'), 'CATALOGOAREAADMINISTRATIVA', 'Catalogo de Areas Adminstrativas', 'Areas Administrativas', 1, now(), (select id from seguridad.modulo_agrupacion where codigo = 'CATALOGO'), 'catalogoAreaAdministrativa', 'fa fa-university', 324);
INSERT INTO seguridad.modulo (id, codigo, descripcion, formatosalida, activo, fecharegistro, idmoduloagrupacion, url, logo, orden) 
	VALUES (nextval('seguridad.modulo_id_seq'), 'CATALOGOENTIDAD', 'Catalogo de Entidades', 'Catalogo de Entidades', 1, now(), (select id from seguridad.modulo_agrupacion where codigo = 'CATALOGO'), 'catalogoEntidades', 'fa fa-university', 325);
INSERT INTO seguridad.modulo (id, codigo, descripcion, formatosalida, activo, fecharegistro, idmoduloagrupacion, url, logo, orden) 
	VALUES (nextval('seguridad.modulo_id_seq'), 'CATALOGODOCUMENTO', 'Catalogo de Documento', 'Catalogo de Documento', 1, now(), (select id from seguridad.modulo_agrupacion where codigo = 'CATALOGO'), 'documento', 'fa fa-file-text-o', 326);
	INSERT INTO seguridad.modulo (id, codigo, descripcion, formatosalida, activo, fecharegistro, idmoduloagrupacion, url, logo, orden) 
	VALUES (nextval('seguridad.modulo_id_seq'), 'CATALOGOTIPODOCUMENTO', 'Catalogo de Tipo Documento', 'Catalogo de Tipo Documento', 1, now(), (select id from seguridad.modulo_agrupacion where codigo = 'CATALOGO'), 'tipoDocumento', 'fa fa-file-text-o', 327);
		
--INSERT MODULO-ACCION
--MODULO-ACCION ANUENCIA
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'CAPTURA'), (select id from seguridad.accion where codigo = 'ACCESAR'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'CAPTURA'), (select id from seguridad.accion where codigo = 'EDITAR'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'CAPTURA'), (select id from seguridad.accion where codigo = 'GENERAR_SOLICITUD'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'CAPTURA'), (select id from seguridad.accion where codigo = 'ENVIAR_SOLICITUD_S.A.I.G.'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'CAPTURA'), (select id from seguridad.accion where codigo = 'ENVIAR_SOLICITUD_VALIDADOR'));	
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'CAPTURA'), (select id from seguridad.accion where codigo = 'GENERAR_OBSERVACIONES'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'CAPTURA'), (select id from seguridad.accion where codigo = 'RECIBIR_OBSERVACIONES'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'CAPTURA'), (select id from seguridad.accion where codigo = 'SOLVENTAR_OBSERVACION'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'CAPTURA'), (select id from seguridad.accion where codigo = 'ENVIAR_CORRECCIONES'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'CAPTURA'), (select id from seguridad.accion where codigo = 'ENVIAR_OBSERVACIONES'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'CAPTURA'), (select id from seguridad.accion where codigo = 'RECIBIR_OBSERVACIONES_SOLVENTADAS'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'CAPTURA'), (select id from seguridad.accion where codigo = 'VISUALIZAR_IFORMACION'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'CAPTURA'), (select id from seguridad.accion where codigo = 'EDITAR_DATOS_GENERALES'));
	
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'CAPTURA'), (select id from seguridad.accion where codigo = 'EDITAR_PERFIL'));
	
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'USUARIO'), (select id from seguridad.accion where codigo = 'EDITAR_USUARIO'));
	
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'CAPTURA'), (select id from seguridad.accion where codigo = 'MODIFICAR_PREVALIDADA'));
--MODULO-ACCION USUARIO	
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'USUARIO'), (select id from seguridad.accion where codigo = 'ACCESAR'));

INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'USUARIO'), (select id from seguridad.accion where codigo = 'EDITAR'));
	
--MODULO-ACCION BANDEJA
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'ACCESAR'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'RECIBIR_FORMATO_RECHAZO'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'RECIBIR_FORMATO_ACEPTACION'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'RECIBIR_SOLICITUD_S.A.I.G.'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'ENVIAR_SOLICITUD_C.M.A.I.G.'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'RECIBIR_SOLICITUD_C.M.A.I.G.'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'ENVIAR_SOLICITUD_D.G.E.I.T.I.C.'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'RECIBIR_ANUENCIA_FIRMA_C.M.A.I.G.'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'FIRMAR_ANUENCIA_C.M.A.I.G.'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'ENVIAR_ANUENCIA_FIRMADA_VALIDADOR'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'RECIBIR_SOLICITUD_D.G.E.I.T.I.C.'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'RECIBIR_ORDEN_IMPRESION_FIRMA_D.G.E.I.T.I.C.'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'IMPRIMIR_FIRMAR_ANUENCIA_D.G.E.I.T.I.C.'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'ENVIAR_ANUENCIA_FIRMA_C.M.A.I.G.'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'RECIBIR_SOLICITUD_VALIDADOR'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'VALIDAR_SOLICITUD'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'RE_VALIDAR_SOLICITUD'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'REVISAR_VALIDACION'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'ENVIAR_FORMATO_RECHAZO'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'ENVIAR_ORDEN_IMPRESION_FIRMA_D.G.E.I.T.I.C.'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'RECIBIR_ANUENCIA_FIRMADA'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'ENVIAR_FORMATO_ACEPTACION'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'APROBAR_VALIDACION'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'ENVIAR_SOLICITUD_PRE_VALIDADA'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'RECIBIR_SOLICITUD_PRE_VALIDADA'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'VISUALIZAR_LISTA_MENU'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'VISUALIZAR_MENU_RESTRINGIDO'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'CANCELAR_ANUENCIA'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'MENU_RECEPCION'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'VER_OTRAS_ENTIDADES'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'DES_VALIDAR'));

--OTROS MODULOS	
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'PROYECTOS'), (select id from seguridad.accion where codigo = 'ACCESAR'));

INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'LISTADOPROYECTO'), (select id from seguridad.accion where codigo = 'ACCESAR'));

INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'PARTIDAS'), (select id from seguridad.accion where codigo = 'ACCESAR'));

INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'LISTADOPARTIDAS'), (select id from seguridad.accion where codigo = 'ACCESAR'));

INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'REPORTESESPECIALES'), (select id from seguridad.accion where codigo = 'ACCESAR'));

INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'REPORTEDEPENDENCIA'), (select id from seguridad.accion where codigo = 'ACCESAR'));

INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'PLANTILLAOFICIO'), (select id from seguridad.accion where codigo = 'ACCESAR'));

INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'PLANTILLADICTAMENVISTOBUENO'), (select id from seguridad.accion where codigo = 'ACCESAR'));

INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'PLANTILLASOLICITUD'), (select id from seguridad.accion where codigo = 'ACCESAR'));

INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'CATALOGOAREAADMINISTRATIVA'), (select id from seguridad.accion where codigo = 'ACCESAR'));

INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'CATALOGOENTIDAD'), (select id from seguridad.accion where codigo = 'ACCESAR'));
	
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'CATALOGODOCUMENTO'), (select id from seguridad.accion where codigo = 'ACCESAR'));
	
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'CATALOGOTIPODOCUMENTO'), (select id from seguridad.accion where codigo = 'ACCESAR'));

--INSERT ROL
insert into seguridad.rol(id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	values(nextval('seguridad.rol_id_seq'), 'ADMINISTRADOR_SISTEMA', 'Rol de administrador del sistema', 'Rol de administrador del sistema', 1, now());

insert into seguridad.rol(id, codigo, descripcion, formatosalida, activo, fecharegistro) 
		values(nextval('seguridad.rol_id_seq'), 'ROL_SOLICITANTE', 'Rol de solicitante', 'Rol de solicitante', 1, now());
		
insert into seguridad.rol(id, codigo, descripcion, formatosalida, activo, fecharegistro) 
		values(nextval('seguridad.rol_id_seq'), 'ROL_S.A.', 'Rol de S.A.', 'Rol de Secretaría de Administración', 1, now());
		
insert into seguridad.rol(id, codigo, descripcion, formatosalida, activo, fecharegistro) 
		values(nextval('seguridad.rol_id_seq'), 'ROL_C.M.A.I.G.', 'Rol de C.M.A.I.G.', 'Rol de C.M.A.I.G.', 1, now());
		
insert into seguridad.rol(id, codigo, descripcion, formatosalida, activo, fecharegistro) 
		values(nextval('seguridad.rol_id_seq'), 'ROL_D.G.E.I.T.I.C.', 'Rol de D.G.E.I.T.I.C.', 'Rol de D.G.E.I.T.I.C.', 1, now());
		
insert into seguridad.rol(id, codigo, descripcion, formatosalida, activo, fecharegistro) 
		values(nextval('seguridad.rol_id_seq'), 'ROL_VALIDADOR', 'Rol de validador de solicitud', 'Rol de validador de solicitud', 1, now());
		
insert into seguridad.rol(id, codigo, descripcion, formatosalida, activo, fecharegistro) 
		values(nextval('seguridad.rol_id_seq'), 'ROL_AUTORIZA', 'Rol de autorización de anuencia', 'Rol de autorización de anuencia', 1, now());

--insert into seguridad.rol(id, codigo, descripcion, formatosalida, activo, fecharegistro) 
--		values(nextval('seguridad.rol_id_seq'), 'ROL_EDICION_DATOS_GENERALES', 'Rol de Edición de Datos Generales', 'Rol de Edición de Datos Generales', 1, now());

--INSERT PERMISO
--PERMISOS ADMIN
insert into seguridad.permiso
select m.id as idmodulo,  a.id as idaccion, (select id from seguridad.rol where codigo = 'ADMINISTRADOR_SISTEMA') as idrol
from seguridad.modulo m
join seguridad.modulo_accion ma on ma.idmodulo = m.id
join seguridad.accion a on a.id = ma.idaccion
where m.codigo in ('CAPTURA', 'BANDEJA','USUARIO', 'PROYECTOS', 'LISTADOPROYECTO', 'PARTIDAS', 'LISTADOPARTIDAS', 'USUARIO', 'REPORTESESPECIALES', 'REPORTEDEPENDENCIA','PLANTILLAOFICIO', 'PLANTILLADICTAMENVISTOBUENO', 'PLANTILLASOLICITUD',
					'CATALOGOAREAADMINISTRATIVA','CATALOGOENTIDAD','CATALOGODOCUMENTO', 'CATALOGOTIPODOCUMENTO')
order by m.id, a.id;

--PERMISOS SOLICITANTE
insert into seguridad.permiso
select m.id as idmodulo,  a.id as idaccion, (select id from seguridad.rol where codigo = 'ROL_SOLICITANTE') as idrol
from seguridad.modulo m
join seguridad.modulo_accion ma on ma.idmodulo = m.id
join seguridad.accion a on a.id = ma.idaccion
where m.codigo in ('CAPTURA', 'BANDEJA') 
and a.codigo in ('GENERAR_SOLICITUD', 'ENVIAR_SOLICITUD_S.A.I.G.', 'ENVIAR_SOLICITUD_VALIDADOR', 'RECIBIR_OBSERVACIONES','SOLVENTAR_OBSERVACION','ENVIAR_CORRECCIONES','RECIBIR_FORMATO_RECHAZO','RECIBIR_FORMATO_ACEPTACION','RECIBIR_SOLICITUD_PRE_VALIDADA',
				'VISUALIZAR_MENU_RESTRINGIDO','EDITAR_PERFIL', 'MODIFICAR_PREVALIDADA')
order by m.id, a.id;

--PERMISOS RECEPCIONISTA_SA
insert into seguridad.permiso
select m.id as idmodulo,  a.id as idaccion, (select id from seguridad.rol where codigo = 'ROL_S.A.') as idrol
from seguridad.modulo m
join seguridad.modulo_accion ma on ma.idmodulo = m.id
join seguridad.accion a on a.id = ma.idaccion
where m.codigo in ('CAPTURA', 'BANDEJA') 
and a.codigo in ('RECIBIR_SOLICITUD_S.A.I.G.', 'ENVIAR_SOLICITUD_C.M.A.I.G.', 'MENU_RECEPCION')
order by m.id, a.id;

--PERMISOS RECEPCIONISTA_C.M.A.I.G.
insert into seguridad.permiso
select m.id as idmodulo,  a.id as idaccion, (select id from seguridad.rol where codigo = 'ROL_C.M.A.I.G.') as idrol
from seguridad.modulo m
join seguridad.modulo_accion ma on ma.idmodulo = m.id
join seguridad.accion a on a.id = ma.idaccion
where m.codigo in ('CAPTURA', 'BANDEJA') 
and a.codigo in ('RECIBIR_SOLICITUD_C.M.A.I.G.', 'ENVIAR_SOLICITUD_D.G.E.I.T.I.C.','RECIBIR_ANUENCIA_FIRMA_C.M.A.I.G.','FIRMAR_ANUENCIA_C.M.A.I.G.', 'ENVIAR_ANUENCIA_FIRMADA_VALIDADOR', 'MENU_RECEPCION')
order by m.id, a.id;

--PERMISOS D.G.E.I.T.I.C.
insert into seguridad.permiso
select m.id as idmodulo,  a.id as idaccion, (select id from seguridad.rol where codigo = 'ROL_D.G.E.I.T.I.C.') as idrol
from seguridad.modulo m
join seguridad.modulo_accion ma on ma.idmodulo = m.id
join seguridad.accion a on a.id = ma.idaccion
where m.codigo in ('CAPTURA', 'BANDEJA') 
and a.codigo in ('RECIBIR_SOLICITUD_D.G.E.I.T.I.C.', 'ENVIAR_SOLICITUD_VALIDADOR','RECIBIR_ORDEN_IMPRESION_FIRMA_D.G.E.I.T.I.C.','IMPRIMIR_FIRMAR_ANUENCIA_D.G.E.I.T.I.C.', 'ENVIAR_ANUENCIA_FIRMA_C.M.A.I.G.',
				 'MENU_RECEPCION')
order by m.id, a.id;

--PERMISOS VALIDADOR
insert into seguridad.permiso
select m.id as idmodulo,  a.id as idaccion, (select id from seguridad.rol where codigo = 'ROL_VALIDADOR') as idrol
from seguridad.modulo m
join seguridad.modulo_accion ma on ma.idmodulo = m.id
join seguridad.accion a on a.id = ma.idaccion
where m.codigo in ('CAPTURA', 'BANDEJA') 
and a.codigo in ('RECIBIR_SOLICITUD_VALIDADOR', 'GENERAR_OBSERVACIONES','ENVIAR_OBSERVACIONES','RECIBIR_OBSERVACIONES_SOLVENTADAS', 'VALIDAR_SOLICITUD', 'ENVIAR_SOLICITUD_PRE_VALIDADA','ENVIAR_FORMATO_RECHAZO', 'VISUALIZAR_IFORMACION', 
				 'VISUALIZAR_LISTA_MENU', 'EDITAR_DATOS_GENERALES')
order by m.id, a.id;

--PERMISOS AUTORIZA
insert into seguridad.permiso
select m.id as idmodulo,  a.id as idaccion, (select id from seguridad.rol where codigo = 'ROL_AUTORIZA') as idrol
from seguridad.modulo m
join seguridad.modulo_accion ma on ma.idmodulo = m.id
join seguridad.accion a on a.id = ma.idaccion
where m.codigo in ('CAPTURA', 'BANDEJA') 
and a.codigo in ('RE_VALIDAR_SOLICITUD','REVISAR_VALIDACION', 'ENVIAR_FORMATO_RECHAZO','ENVIAR_ORDEN_IMPRESION_FIRMA_D.G.E.I.T.I.C.','RECIBIR_ANUENCIA_FIRMADA', 'ENVIAR_FORMATO_ACEPTACION', 'APROBAR_VALIDACION', 'VISUALIZAR_IFORMACION', 
				 'VISUALIZAR_LISTA_MENU')
order by m.id, a.id;

--PERMISO DE ROL DE EDICION DE DATOS GENERALES.
/*insert into seguridad.permiso
select m.id as idmodulo,  a.id as idaccion, (select id from seguridad.rol where codigo = 'ROL_EDICION_DATOS_GENERALES') as idrol
from seguridad.modulo m
join seguridad.modulo_accion ma on ma.idmodulo = m.id
join seguridad.accion a on a.id = ma.idaccion
where m.codigo in ('CAPTURA') 
and a.codigo in ('EDITAR_DATOS_GENERALES')
order by m.id, a.id;*/

--INSERT USUARIO
INSERT INTO seguridad.usuario(
    id, usuario, nombre,apellidopaterno,apellidomaterno,tituloabreviado, password, activo, editable, fechaexpiracuenta, fechaexpirapass, fecharegistro)
VALUES (200, 'sistema', 'Administrador del sistema','Sistema','Sistema','Ing.', '$2a$10$J.57oUL98TOxX7C1F5nI9OnI0WD0sES47.cwKAMDNY9SXXs78xFp.', 1, 0, null, null, now());

INSERT INTO seguridad.usuario(
    id, usuario, nombre,apellidopaterno,apellidomaterno,tituloabreviado,password, activo, editable, fechaexpiracuenta, fechaexpirapass, fecharegistro)
VALUES (201, 'solicitante', 'Solicitante','solicitante','solicitante','Lic.' ,'$2a$10$bpf4K.V4p/KT.HOdXY1pu.wmibIGCI1XsTvbRvzPP8OjJ.wMzNYQK', 1, 0, null, null, now());

INSERT INTO seguridad.usuario(
    id, usuario, nombre,apellidopaterno,apellidomaterno,tituloabreviado, password, activo, editable, fechaexpiracuenta, fechaexpirapass, fecharegistro)
VALUES (202, 'recepcionista_SA', 'Recepcionista_SA','Recepcionista','Recepcionista','Lic.', '$2a$10$bpf4K.V4p/KT.HOdXY1pu.wmibIGCI1XsTvbRvzPP8OjJ.wMzNYQK', 1, 0, null, null, now());

INSERT INTO seguridad.usuario(
    id, usuario, nombre,apellidopaterno,apellidomaterno, tituloabreviado,password, activo, editable, fechaexpiracuenta, fechaexpirapass, fecharegistro)
VALUES (203, 'recepcionista_C.M.A.I.G.', 'Recepcionista_C.M.A.I.G.','Recepcionista','Recepcionista','Lic.', '$2a$10$bpf4K.V4p/KT.HOdXY1pu.wmibIGCI1XsTvbRvzPP8OjJ.wMzNYQK', 1, 0, null, null, now());

INSERT INTO seguridad.usuario(
    id, usuario, nombre,apellidopaterno,apellidomaterno,tituloabreviado, password, activo, editable, fechaexpiracuenta, fechaexpirapass, fecharegistro)
VALUES (2004, 'director_general', 'Director_general','Director','Director','Ing.', '$2a$10$bpf4K.V4p/KT.HOdXY1pu.wmibIGCI1XsTvbRvzPP8OjJ.wMzNYQK', 1, 0, null, null, now());

INSERT INTO seguridad.usuario(
    id, usuario, nombre,apellidopaterno,apellidomaterno,tituloabreviado, password, activo, editable, fechaexpiracuenta, fechaexpirapass, fecharegistro)
VALUES (205, 'Validador', 'Validador','Validador','Validador','Ing.', '$2a$10$bpf4K.V4p/KT.HOdXY1pu.wmibIGCI1XsTvbRvzPP8OjJ.wMzNYQK', 1, 0, null, null, now());

INSERT INTO seguridad.usuario(
    id, usuario, nombre,apellidopaterno,apellidomaterno,tituloabreviado, password, activo, editable, fechaexpiracuenta, fechaexpirapass, fecharegistro)
VALUES (206, 'autorizador', 'Autorizador','Autorizador','Autorizador','Ing.', '$2a$10$bpf4K.V4p/KT.HOdXY1pu.wmibIGCI1XsTvbRvzPP8OjJ.wMzNYQK', 1, 0, null, null, now());



--INSERT USUARIO ROL
insert into seguridad.usuario_rol(idusuario, idrol)
values((select id from seguridad.usuario where usuario = 'sistema'),(select id from seguridad.rol where codigo = 'ADMINISTRADOR_SISTEMA'));

insert into seguridad.usuario_rol(idusuario, idrol)
values((select id from seguridad.usuario where usuario = 'solicitante'),(select id from seguridad.rol where codigo = 'ROL_SOLICITANTE'));

insert into seguridad.usuario_rol(idusuario, idrol)
values((select id from seguridad.usuario where usuario = 'recepcionista_SA'),(select id from seguridad.rol where codigo = 'ROL_S.A.'));

insert into seguridad.usuario_rol(idusuario, idrol)
values((select id from seguridad.usuario where usuario = 'recepcionista_C.M.A.I.G.'),(select id from seguridad.rol where codigo = 'ROL_C.M.A.I.G.'));

insert into seguridad.usuario_rol(idusuario, idrol)
values((select id from seguridad.usuario where usuario = 'director_general'),(select id from seguridad.rol where codigo = 'ROL_D.G.E.I.T.I.C.'));

insert into seguridad.usuario_rol(idusuario, idrol)
values((select id from seguridad.usuario where usuario = 'Validador'),(select id from seguridad.rol where codigo = 'ROL_VALIDADOR'));

insert into seguridad.usuario_rol(idusuario, idrol)
values((select id from seguridad.usuario where usuario = 'autorizador'),(select id from seguridad.rol where codigo = 'ROL_AUTORIZA'));

--insert into seguridad.usuario_rol(idusuario, idrol)
--values((select id from seguridad.usuario where usuario = 'Validador'),(select id from seguridad.rol where codigo = 'ROL_EDICION_DATOS_GENERALES'));



--INSERT ENTIDADES FEDERATIVAS
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'01','Aguascalientes',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'02','Baja California',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'03','Baja California Sur',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'04','Campeche',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'05','Chiapas',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'06','Chihuahua',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'07','Coahuila de Zaragoza',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'08','Colima',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'09','Ciudad de Mexico',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'10','Durango',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'11','Guanajuato',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'12','Guerrero',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'13','Hidalgo',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'14','Jalisco',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'15','México',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'16','Michoacán',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'17','Morelos',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'18','Nayarit',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'19','Nuevo León',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'20','Oaxaca',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'21','Puebla',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'22','Querétaro',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'23','Quintana Roo',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'24','San Luis Potosí',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'25','Sinaloa',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'26','Sonora',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'27','Tabasco',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'28','Tamaulipas',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'29','Tlaxcala',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'30','Veracruz',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'31','Yucatán',1,now());
Insert into seguridad.entidadfederativa (id,codigo,descripcion,activo,fecharegistro) values (nextval('seguridad.entidadfederativa_id_seq'),'32','Zacatecas',1,now());

--INSERT DE MUNICIPIOS
Insert into seguridad.municipio (id,codigo,descripcion,activo,fecharegistro,identidadfederativa) values (1849,'001','Balancán',1,now(),(select id from seguridad.entidadfederativa where codigo = '27'));
Insert into seguridad.municipio (id,codigo,descripcion,activo,fecharegistro,identidadfederativa) values (1850,'002','Cárdenas',1,now(),(select id from seguridad.entidadfederativa where codigo = '27'));
Insert into seguridad.municipio (id,codigo,descripcion,activo,fecharegistro,identidadfederativa) values (1851,'003','Centla',1,now(),(select id from seguridad.entidadfederativa where codigo = '27'));
Insert into seguridad.municipio (id,codigo,descripcion,activo,fecharegistro,identidadfederativa) values (1852,'004','Centro',1,now(),(select id from seguridad.entidadfederativa where codigo = '27'));
Insert into seguridad.municipio (id,codigo,descripcion,activo,fecharegistro,identidadfederativa) values (1853,'005','Comalcalco',1,now(),(select id from seguridad.entidadfederativa where codigo = '27'));
Insert into seguridad.municipio (id,codigo,descripcion,activo,fecharegistro,identidadfederativa) values (1854,'006','Cunduacán',1,now(),(select id from seguridad.entidadfederativa where codigo = '27'));
Insert into seguridad.municipio (id,codigo,descripcion,activo,fecharegistro,identidadfederativa) values (1855,'007','Emiliano Zapata',1,now(),(select id from seguridad.entidadfederativa where codigo = '27'));
Insert into seguridad.municipio (id,codigo,descripcion,activo,fecharegistro,identidadfederativa) values (1856,'008','Huimanguillo',1,now(),(select id from seguridad.entidadfederativa where codigo = '27'));
Insert into seguridad.municipio (id,codigo,descripcion,activo,fecharegistro,identidadfederativa) values (1857,'009','Jalapa',1,now(),(select id from seguridad.entidadfederativa where codigo = '27'));
Insert into seguridad.municipio (id,codigo,descripcion,activo,fecharegistro,identidadfederativa) values (1858,'010','Jalpa de Méndez',1,now(),(select id from seguridad.entidadfederativa where codigo = '27'));
Insert into seguridad.municipio (id,codigo,descripcion,activo,fecharegistro,identidadfederativa) values (1859,'011','Jonuta',1,now(),(select id from seguridad.entidadfederativa where codigo = '27'));
Insert into seguridad.municipio (id,codigo,descripcion,activo,fecharegistro,identidadfederativa) values (1860,'012','Macuspana',1,now(),(select id from seguridad.entidadfederativa where codigo = '27'));
Insert into seguridad.municipio (id,codigo,descripcion,activo,fecharegistro,identidadfederativa) values (1861,'013','Nacajuca',1,now(),(select id from seguridad.entidadfederativa where codigo = '27'));
Insert into seguridad.municipio (id,codigo,descripcion,activo,fecharegistro,identidadfederativa) values (1862,'014','Paraíso',1,now(),(select id from seguridad.entidadfederativa where codigo = '27'));
Insert into seguridad.municipio (id,codigo,descripcion,activo,fecharegistro,identidadfederativa) values (1863,'015','Tacotalpa',1,now(),(select id from seguridad.entidadfederativa where codigo = '27'));
Insert into seguridad.municipio (id,codigo,descripcion,activo,fecharegistro,identidadfederativa) values (1864,'016','Teapa',1,now(),(select id from seguridad.entidadfederativa where codigo = '27'));
Insert into seguridad.municipio (id,codigo,descripcion,activo,fecharegistro,identidadfederativa) values (1865,'017','Tenosique',1,now(),(select id from seguridad.entidadfederativa where codigo = '27'));


--PERMISOS PARA MODULO AGRUPADOR DE MONITOR
INSERT INTO seguridad.modulo_agrupacion (id, codigo, descripcion, formatosalida, activo, fecharegistro, orden) 
	VALUES (nextval('seguridad.moduloagrupacion_id_seq'), 'MONITOR', 'Agrupacion de monitor de estatus de la anuencia', 'Monitor de anuencias por estatus', 1, now(), 101);

INSERT INTO seguridad.modulo (id, codigo, descripcion, formatosalida, activo, fecharegistro, idmoduloagrupacion, url, logo, orden) 
VALUES (nextval('seguridad.modulo_id_seq'), 'MONITOR', 'Monitor', 'Monitor', 1, now(), (select id from seguridad.modulo_agrupacion where codigo = 'MONITOR'), 'Monitor', 'fa fa-file-text-o', 328);
	
	
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
VALUES (nextval('seguridad.accion_id_seq'), 'MONITOR_CAPTURA', 'Permite ver el monitor de captura.', 'Permite ver el monitor de captura.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
VALUES (nextval('seguridad.accion_id_seq'), 'MONITOR_ENVIADA', 'Permite ver el monitor de anuencias enviadas.', 'Permite ver el monitor de anuencias enviadas.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro)  
VALUES (nextval('seguridad.accion_id_seq'), 'MONITOR_PREVALIDADA', 'Permite ver el monitor de anuencias en prevalidación.', 'Permite ver el monitor de anuencias en prevalidación.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
VALUES (nextval('seguridad.accion_id_seq'), 'MONITOR_ENVALIDACION', 'Permite ver el monitor de anuencias enviadas.', 'Permite ver el monitor de anuencias enviadas.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
VALUES (nextval('seguridad.accion_id_seq'), 'MONITOR_CONOBSERVACION', 'Permite ver el monitor de anuencias con observaciones.', 'Permite ver el monitor de anuencias con observaciones.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
VALUES (nextval('seguridad.accion_id_seq'), 'MONITOR_SOLVENTADA', 'Permite ver el monitor de anuencias con observaciones.', 'Permite ver el monitor de anuencias con observaciones.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
VALUES (nextval('seguridad.accion_id_seq'), 'MONITOR_VALIDADA', 'Permite ver el monitor de anuencias validadas.', 'Permite ver el monitor de anuencias validadas.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
VALUES (nextval('seguridad.accion_id_seq'), 'MONITOR_AUTORIZADA', 'Permite ver el monitor de anuencias autorizadas.', 'Permite ver el monitor de anuencias autorizadas.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
VALUES (nextval('seguridad.accion_id_seq'), 'MONITOR_FINALIZADA', 'Permite ver el monitor de anuencias finalizadas.', 'Permite ver el monitor de anuencias finalizadas.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
VALUES (nextval('seguridad.accion_id_seq'), 'MONITOR_RECHAZADA', 'Permite ver el monitor de anuencias rechazadas.', 'Permite ver el monitor de anuencias rechazadas.', 1, now());
INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
VALUES (nextval('seguridad.accion_id_seq'), 'MONITOR_CANCELADAS', 'Permite ver el monitor de anuencias canceladas.', 'Permite ver el monitor de anuencias canceladas.', 1, now());

--CONTROL DE PERMISO DE MONITOS DE ESTATUS DE LA ANUENCIA.
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
VALUES ((select id from seguridad.modulo where codigo = 'MONITOR'), (select id from seguridad.accion where codigo = 'MONITOR_CAPTURA'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
VALUES ((select id from seguridad.modulo where codigo = 'MONITOR'), (select id from seguridad.accion where codigo = 'MONITOR_ENVIADA'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
VALUES ((select id from seguridad.modulo where codigo = 'MONITOR'), (select id from seguridad.accion where codigo = 'MONITOR_PREVALIDADA'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
VALUES ((select id from seguridad.modulo where codigo = 'MONITOR'), (select id from seguridad.accion where codigo = 'MONITOR_ENVALIDACION'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
VALUES ((select id from seguridad.modulo where codigo = 'MONITOR'), (select id from seguridad.accion where codigo = 'MONITOR_CONOBSERVACION'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
VALUES ((select id from seguridad.modulo where codigo = 'MONITOR'), (select id from seguridad.accion where codigo = 'MONITOR_SOLVENTADA'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
VALUES ((select id from seguridad.modulo where codigo = 'MONITOR'), (select id from seguridad.accion where codigo = 'MONITOR_VALIDADA'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
VALUES ((select id from seguridad.modulo where codigo = 'MONITOR'), (select id from seguridad.accion where codigo = 'MONITOR_AUTORIZADA'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
VALUES ((select id from seguridad.modulo where codigo = 'MONITOR'), (select id from seguridad.accion where codigo = 'MONITOR_FINALIZADA'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
VALUES ((select id from seguridad.modulo where codigo = 'MONITOR'), (select id from seguridad.accion where codigo = 'MONITOR_RECHAZADA'));
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
VALUES ((select id from seguridad.modulo where codigo = 'MONITOR'), (select id from seguridad.accion where codigo = 'MONITOR_CANCELADAS'));


insert into seguridad.permiso
select m.id as idmodulo,  a.id as idaccion, (select id from seguridad.rol where codigo = 'ADMINISTRADOR_SISTEMA') as idrol
from seguridad.modulo m
join seguridad.modulo_accion ma on ma.idmodulo = m.id
join seguridad.accion a on a.id = ma.idaccion
where m.codigo in ('MONITOR') 
and a.codigo in ('MONITOR_CAPTURA','MONITOR_ENVIADA','MONITOR_PREVALIDADA','MONITOR_ENVALIDACION','MONITOR_CONOBSERVACION','MONITOR_SOLVENTADA',
'MONITOR_VALIDADA','MONITOR_AUTORIZADA','MONITOR_FINALIZADA','MONITOR_RECHAZADA','MONITOR_CANCELADAS')
order by m.id, a.id;

--PERMISOS SOLICITANTE
insert into seguridad.permiso
select m.id as idmodulo,  a.id as idaccion, (select id from seguridad.rol where codigo = 'ROL_SOLICITANTE') as idrol
from seguridad.modulo m
join seguridad.modulo_accion ma on ma.idmodulo = m.id
join seguridad.accion a on a.id = ma.idaccion
where m.codigo in ('MONITOR') 
and a.codigo in ('MONITOR_CAPTURA','MONITOR_PREVALIDADA','MONITOR_CONOBSERVACION','MONITOR_RECHAZADA','MONITOR_CANCELADAS')
order by m.id, a.id;

--PERMISOS VALIDADOR
insert into seguridad.permiso
select m.id as idmodulo,  a.id as idaccion, (select id from seguridad.rol where codigo = 'ROL_VALIDADOR') as idrol
from seguridad.modulo m
join seguridad.modulo_accion ma on ma.idmodulo = m.id
join seguridad.accion a on a.id = ma.idaccion
where m.codigo in ('MONITOR') 
and a.codigo in ('MONITOR_ENVIADA','MONITOR_PREVALIDADA', 'MONITOR_ENVALIDACION','MONITOR_SOLVENTADA',
'MONITOR_VALIDADA','MONITOR_AUTORIZADA','MONITOR_FINALIZADA','MONITOR_RECHAZADA','MONITOR_CANCELADAS')
order by m.id, a.id;

--PERMISOS AUTORIZA
insert into seguridad.permiso
select m.id as idmodulo,  a.id as idaccion, (select id from seguridad.rol where codigo = 'ROL_AUTORIZA') as idrol
from seguridad.modulo m
join seguridad.modulo_accion ma on ma.idmodulo = m.id
join seguridad.accion a on a.id = ma.idaccion
where m.codigo in ('MONITOR') 
and a.codigo in ('MONITOR_ENVIADA','MONITOR_PREVALIDADA', 'MONITOR_ENVALIDACION','MONITOR_SOLVENTADA',
'MONITOR_VALIDADA','MONITOR_AUTORIZADA','MONITOR_FINALIZADA','MONITOR_RECHAZADA','MONITOR_CANCELADAS')
order by m.id, a.id;

INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
VALUES (nextval('seguridad.accion_id_seq'), 'FILTRO_ANUENCIA_SOLICITANTE', 'Permite ver las anuencias correspondiente al solicitante', 'Permite ver anuencias del solicitante.', 1, now());

INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
VALUES ((select id from seguridad.modulo where codigo = 'BANDEJA'), (select id from seguridad.accion where codigo = 'FILTRO_ANUENCIA_SOLICITANTE'));

insert into seguridad.permiso(idmodulo,idaccion,idrol)
values((select id from seguridad.modulo where codigo = 'BANDEJA'),(select id from seguridad.accion where codigo = 'FILTRO_ANUENCIA_SOLICITANTE'),(select id from seguridad.rol where codigo = 'ROL_SOLICITANTE'));