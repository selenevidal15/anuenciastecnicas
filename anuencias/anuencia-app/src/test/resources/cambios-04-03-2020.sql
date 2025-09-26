--Alta del módulo de Tiupo de observación 

INSERT INTO seguridad.modulo (id, codigo, descripcion, formatosalida, activo, fecharegistro, idmoduloagrupacion, url, logo, orden) 
VALUES (nextval('seguridad.modulo_id_seq'), 'TIPOOBSERVACION', 'Catalogo de Tipo de Observación', 'Tipo de Observación', 1, now(), (select id from seguridad.modulo_agrupacion where codigo = 'CATALOGO'), 'tipoObservacion', 'fa fa-university', 331);
	
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
VALUES ((select id from seguridad.modulo where codigo = 'TIPOOBSERVACION'), (select id from seguridad.accion where codigo = 'ACCESAR'));
	

insert into seguridad.permiso(idmodulo,idaccion,idrol)
values((select id from seguridad.modulo where codigo = 'TIPOOBSERVACION'),(select id from seguridad.accion where codigo = 'ACCESAR'),(select id from seguridad.rol where codigo = 'ADMINISTRADOR_SISTEMA'));

		
insert into seguridad.permiso(idmodulo,idaccion,idrol)
values((select id from seguridad.modulo where codigo = 'TIPOOBSERVACION'),(select id from seguridad.accion where codigo = 'ACCESAR'),(select id from seguridad.rol where codigo = 'ROL_VALIDADOR'));

--Se agrega la columna de activo al catalogo de colores
ALTER TABLE anuencia.cat_colores ADD COLUMN activo_color smallint default 1;

ALTER TABLE anuencia.cat_colores ADD COLUMN orden_color integer ;

--Alta del módulo de Catálogo de Colores 

INSERT INTO seguridad.modulo (id, codigo, descripcion, formatosalida, activo, fecharegistro, idmoduloagrupacion, url, logo, orden) 
VALUES (nextval('seguridad.modulo_id_seq'), 'CATALOGOCOLORES', 'Catalogo de Colores', 'Catálogo de Colores', 1, now(), (select id from seguridad.modulo_agrupacion where codigo = 'CATALOGO'), 'catalogoColores', 'fa fa-university', 332);
	
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
VALUES ((select id from seguridad.modulo where codigo = 'CATALOGOCOLORES'), (select id from seguridad.accion where codigo = 'ACCESAR'));
	

insert into seguridad.permiso(idmodulo,idaccion,idrol)
values((select id from seguridad.modulo where codigo = 'CATALOGOCOLORES'),(select id from seguridad.accion where codigo = 'ACCESAR'),(select id from seguridad.rol where codigo = 'ADMINISTRADOR_SISTEMA'));

		
insert into seguridad.permiso(idmodulo,idaccion,idrol)
values((select id from seguridad.modulo where codigo = 'CATALOGOCOLORES'),(select id from seguridad.accion where codigo = 'ACCESAR'),(select id from seguridad.rol where codigo = 'ROL_VALIDADOR'));