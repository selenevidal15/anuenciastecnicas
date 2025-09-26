--Alta del módulo de Tiupo de observación 

INSERT INTO seguridad.modulo (id, codigo, descripcion, formatosalida, activo, fecharegistro, idmoduloagrupacion, url, logo, orden) 
VALUES (nextval('seguridad.modulo_id_seq'), 'CATALOGOIMAGENES', 'Catálogo de Imagenes', 'Catálogo de Imagenes', 1, now(), (select id from seguridad.modulo_agrupacion where codigo = 'CATALOGO'), 'catalogoImagenes', 'fa fa-university', 333);
	
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
VALUES ((select id from seguridad.modulo where codigo = 'CATALOGOIMAGENES'), (select id from seguridad.accion where codigo = 'ACCESAR'));
	

insert into seguridad.permiso(idmodulo,idaccion,idrol)
values((select id from seguridad.modulo where codigo = 'CATALOGOIMAGENES'),(select id from seguridad.accion where codigo = 'ACCESAR'),(select id from seguridad.rol where codigo = 'ADMINISTRADOR_SISTEMA'));

		
insert into seguridad.permiso(idmodulo,idaccion,idrol)
values((select id from seguridad.modulo where codigo = 'CATALOGOIMAGENES'),(select id from seguridad.accion where codigo = 'ACCESAR'),(select id from seguridad.rol where codigo = 'ROL_VALIDADOR'));



--Se agrega la columna de descripcion al catalogo de imagenes

ALTER TABLE anuencia.cat_imagenes ADD COLUMN descripcion_imagen character varying(300);
